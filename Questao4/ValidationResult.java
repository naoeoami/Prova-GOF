package Questao4;

/**
 * Resultado de validação com opção de instruir a cadeia a pular o próximo.
 */
public class ValidationResult {
    public final boolean passed;
    public final String message;
    public final boolean skipNext;

    private ValidationResult(boolean passed, String message, boolean skipNext) {
        this.passed = passed;
        this.message = message;
        this.skipNext = skipNext;
    }

    public static ValidationResult pass(String msg) {
        return new ValidationResult(true, msg, false);
    }

    public static ValidationResult pass(String msg, boolean skipNext) {
        return new ValidationResult(true, msg, skipNext);
    }

    public static ValidationResult fail(String msg) {
        return new ValidationResult(false, msg, false);
    }
}
