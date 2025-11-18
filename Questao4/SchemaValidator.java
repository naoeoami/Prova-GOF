package Questao4;

/**
 * Valida esquema de forma bem simples: verifica presença de tags mínimas.
 */
public class SchemaValidator extends AbstractValidator {

    public SchemaValidator(long timeoutMillis) {
        super("SchemaValidator", timeoutMillis);
    }

    @Override
    protected ValidationResult doValidate(Document doc) throws Exception {
        if (doc.xml == null || !doc.xml.contains("<xml>")) {
            return ValidationResult.fail("XML inválido: schema não corresponde");
        }
        return ValidationResult.pass("Schema OK");
    }
}
