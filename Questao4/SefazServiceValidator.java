package Questao4;

/**
 * Simula consulta a SEFAZ.
 */
public class SefazServiceValidator extends AbstractValidator {

    public SefazServiceValidator(long timeoutMillis) {
        super("SefazServiceValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        if (doc.numero.endsWith("5")) {
            return ValidationResult.fail("SEFAZ retornou erro");
        }
        doc.protocoloSefaz = "PROTO-" + doc.numero;
        return ValidationResult.pass("SEFAZ OK, protocolo=" + doc.protocoloSefaz);
    }
}
