package Questao4;

public interface Validator {
    ValidationResult validate(Document doc) throws Exception;
    String getName();
    long getTimeoutMillis();

    default boolean isRollbackable() { return false; }
    default void rollback(Document doc) { /* noop */ }
}
