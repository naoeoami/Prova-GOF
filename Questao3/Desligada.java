package Questao3;

public class Desligada implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("[Desligada] Iniciando sequência de partida...");
        usina.setEstado(new OperacaoNormal());
    }
}
