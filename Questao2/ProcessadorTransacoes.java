package Questao2;

public interface ProcessadorTransacoes {
    RespostaModerna autorizar(String numeroCartao, double valor, String moeda);
}
