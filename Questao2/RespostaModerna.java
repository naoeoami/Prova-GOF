package Questao2;

/**
 * Resposta simples usada pela interface moderna.
 */
public class RespostaModerna {
    private final boolean aprovado;
    private final String autorizationCode;

    public RespostaModerna(boolean aprovado, String autorizationCode) {
        this.aprovado = aprovado;
        this.autorizationCode = autorizationCode;
    }

    @Override
    public String toString() {
        if (aprovado) {
            return "Aprovada - código: " + autorizationCode;
        }
        return "Rejeitada";
    }
}
