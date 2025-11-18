package Questao3;

public class ModoManutencao implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("[Manutenção] Operações normais suspensas enquanto manutenção ativa.");
    }
}
