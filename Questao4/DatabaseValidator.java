package Questao4;

import java.util.HashSet;
import java.util.Set;

/**
 * Validador que simula inserção em DB e suporta rollback.
 */
public class DatabaseValidator extends AbstractValidator {

    private static final Set<String> banco = new HashSet<>();

    public DatabaseValidator(long timeoutMillis) {
        super("DatabaseValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        synchronized (banco) {
            if (banco.contains(doc.numero)) {
                doc.marcadoDuplicado = true;
                return ValidationResult.fail("Documento duplicado");
            }
            banco.add(doc.numero);
            doc.inseridoNoBanco = true;
        }
        return ValidationResult.pass("Inserido no banco (simulado)");
    }

    @Override
    public boolean isRollbackable() {
        return true;
    }

    @Override
    public void rollback(Document doc) {
        synchronized (banco) {
            if (doc.inseridoNoBanco && banco.contains(doc.numero)) {
                banco.remove(doc.numero);
                doc.inseridoNoBanco = false;
                System.out.println("[DatabaseValidator] rollback: removido " + doc.numero);
            }
        }
    }
}
