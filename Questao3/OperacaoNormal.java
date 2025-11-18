package Questao3;

public class OperacaoNormal implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("[Operação Normal] Tudo nominal.");
        if (usina.temperatura > 310) {
            System.out.println("[Operação Normal] Temperatura elevada -> Alerta Amarelo");
            usina.setEstado(new AlertaAmarelo());
        }
    }
}
