package Questao4;

/**
 * Checa regras fiscais básicas (simulação).
 */
public class RegrasFiscaisValidator extends AbstractValidator {

    public RegrasFiscaisValidator(long timeoutMillis) {
        super("RegrasFiscaisValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        double imposto = doc.valor * 0.1; // 10% fictício
        if (doc.numero.endsWith("9")) {
            return ValidationResult.fail("Inconsistência no cálculo do imposto");
        }
        return ValidationResult.pass("Regras fiscais OK");
    }
}
