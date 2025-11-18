package Questao4;

import java.util.concurrent.*;

/**
 * Base que executa a validação com timeout.
 */
public abstract class AbstractValidator implements Validator {
    private final String nome;
    private final long timeoutMillis;
    private static final ExecutorService executor = Executors.newCachedThreadPool();

    public AbstractValidator(String nome, long timeoutMillis) {
        this.nome = nome;
        this.timeoutMillis = timeoutMillis;
    }

    protected abstract ValidationResult doValidate(Document doc) throws Exception;

    @Override
    public ValidationResult validate(Document doc) throws Exception {
        Future<ValidationResult> fut = executor.submit(() -> doValidate(doc));
        try {
            return fut.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (TimeoutException te) {
            fut.cancel(true);
            return ValidationResult.fail(nome + " TIMEOUT");
        } catch (ExecutionException ee) {
            Throwable c = ee.getCause();
            return ValidationResult.fail(nome + " erro: " + (c == null ? ee.getMessage() : c.getMessage()));
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            return ValidationResult.fail(nome + " interrompido");
        }
    }

    @Override
    public String getName() {
        return nome;
    }

    @Override
    public long getTimeoutMillis() {
        return timeoutMillis;
    }
}
