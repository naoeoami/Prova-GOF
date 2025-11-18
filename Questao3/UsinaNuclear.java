package Questao3;

/**
 * Contexto da máquina de estados da usina.
 */
public class UsinaNuclear {

    private EstadoUsina estadoAtual;
    public int temperatura;
    public boolean falhaResfriamento;
    public boolean manutencaoAtivada;

    public UsinaNuclear() {
        this.estadoAtual = new Desligada();
    }

    public void setEstado(EstadoUsina novo) {
        if (manutencaoAtivada) {
            this.estadoAtual = new ModoManutencao();
        } else {
            this.estadoAtual = novo;
        }
    }

    public void ativarManutencao() {
        manutencaoAtivada = true;
        this.estadoAtual = new ModoManutencao();
    }

    public void desativarManutencao() {
        manutencaoAtivada = false;
        this.estadoAtual = new OperacaoNormal();
    }

    public void executarControle() {
        estadoAtual.avaliar(this);
    }
}
