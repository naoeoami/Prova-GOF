package Questao4;

/**
 * Valida certificado (simulado).
 */
public class CertificadoValidator extends AbstractValidator {

    public CertificadoValidator(long timeoutMillis) {
        super("CertificadoValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        if (!doc.certificadoValido) {
            return ValidationResult.fail("Certificado inválido/expirado");
        }
        if (doc.revogado) {
            return ValidationResult.fail("Certificado revogado");
        }
        return ValidationResult.pass("Certificado OK");
    }
}
