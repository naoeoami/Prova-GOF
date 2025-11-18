package Questao3;

public class AlertaVermelho implements EstadoUsina {
    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("[Alerta Vermelho] Criticidade! Avaliando falhas.");
        if (usina.falhaResfriamento) {
            System.out.println("[Alerta Vermelho] Falha de resfriamento detectada -> Emergência");
            usina.setEstado(new Emergencia());
            return;
        }
        if (usina.temperatura <= 360) {
            System.out.println("[Alerta Vermelho] Resfriamento em progresso -> Alerta Amarelo");
            usina.setEstado(new AlertaAmarelo());
        }
    }
}
