package Questao2;

/**
 * Demo do adapter entre interface moderna e sistema legado.
 */
public class Main {
    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes proc = new TransacaoAdapter(legado);

        RespostaModerna r = proc.autorizar("5555 4444 3333 2222", 450.0, "BRL");
        System.out.println(r);
    }
}
