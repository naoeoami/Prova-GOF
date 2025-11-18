package Questao4;

/**
 * Representação simplificada de um documento fiscal.
 */
public class Document {
    public String xml;
    public String numero;
    public double valor;
    public boolean certificadoValido = true;
    public boolean revogado = false;
    public boolean inseridoNoBanco = false;
    public boolean marcadoDuplicado = false;
    public String protocoloSefaz = null;

    public Document(String xml, String numero, double valor) {
        this.xml = xml;
        this.numero = numero;
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Document{numero='" + numero + "', valor=" + valor + ", certificado=" + certificadoValido
                + ", inserido=" + inseridoNoBanco + ", protocolo=" + protocoloSefaz + "}";
    }
}
