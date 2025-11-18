package Questao3;

/**
 * Estado de alerta com transição para vermelho se se mantiver crítico.
 */
public class AlertaAmarelo implements EstadoUsina {
    private final long inicio = System.currentTimeMillis();

    @Override
    public void avaliar(UsinaNuclear usina) {
        System.out.println("[Alerta Amarelo] Monitorando...");
        long secs = (System.currentTimeMillis() - inicio) / 1000;
        if (usina.temperatura > 420 && secs > 25) {
            System.out.println("[Alerta Amarelo] Persistência de criticidade -> Alerta Vermelho");
            usina.setEstado(new AlertaVermelho());
            return;
        }
        if (usina.temperatura <= 300) {
            System.out.println("[Alerta Amarelo] Temperatura normalizada -> Operação Normal");
            usina.setEstado(new OperacaoNormal());
        }
    }
}
