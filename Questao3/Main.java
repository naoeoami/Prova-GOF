package Questao3;

/**
 * Demonstração do fluxo de estados.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        UsinaNuclear usina = new UsinaNuclear();

        usina.executarControle(); // Desligada -> OperacaoNormal
        usina.temperatura = 320;
        usina.executarControle(); // -> Alerta Amarelo

        Thread.sleep(26000);
        usina.temperatura = 430;
        usina.executarControle(); // -> Alerta Vermelho

        usina.falhaResfriamento = true;
        usina.executarControle(); // -> Emergencia
    }
}
