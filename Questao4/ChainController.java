package Questao4;

import java.util.ArrayList;
import java.util.List;

/**
 * Controla a execução sequencial dos validadores, com rollback e skipNext.
 */
public class ChainController {

    private final List<Validator> validators = new ArrayList<>();
    private final CircuitBreaker cb;

    public ChainController(CircuitBreaker cb) {
        this.cb = cb;
    }

    public void add(Validator v) {
        validators.add(v);
    }

    public ValidationResult execute(Document doc) {
        if (cb.isOpen()) {
            return ValidationResult.fail("Circuit breaker aberto, execução abortada");
        }

        List<Validator> executadosRollback = new ArrayList<>();
        for (int i = 0; i < validators.size(); i++) {
            Validator v = validators.get(i);
            try {
                System.out.println("[Chain] Executando: " + v.getName());
                ValidationResult res = v.validate(doc);
                if (res.passed) {
                    System.out.println("[Chain] OK: " + v.getName() + " -> " + res.message);
                    cb.recordSuccess();
                    if (v.isRollbackable()) executadosRollback.add(v);
                    if (res.skipNext) {
                        i++;
                        System.out.println("[Chain] Pulando próximo por instrução de " + v.getName());
                    }
                    continue;
                } else {
                    System.out.println("[Chain] FALHA em " + v.getName() + ": " + res.message);
                    cb.recordFailure();
                    rollbackExecutados(executadosRollback, doc);
                    return res;
                }
            } catch (Exception e) {
                System.out.println("[Chain] Exceção em " + v.getName() + ": " + e.getMessage());
                cb.recordFailure();
                rollbackExecutados(executadosRollback, doc);
                return ValidationResult.fail(v.getName() + " lançou exceção: " + e.getMessage());
            }
        }
        return ValidationResult.pass("Tudo OK");
    }

    private void rollbackExecutados(List<Validator> executados, Document doc) {
        for (int j = executados.size() - 1; j >= 0; j--) {
            Validator rv = executados.get(j);
            try {
                System.out.println("[Chain] Rollback: " + rv.getName());
                rv.rollback(doc);
            } catch (Exception ex) {
                System.out.println("[Chain] Falha no rollback de " + rv.getName() + ": " + ex.getMessage());
            }
        }
    }
}
