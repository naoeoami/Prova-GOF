package Questao1;

/**
 * Contexto que delega o cálculo à estratégia atual.
 */
public class RiscoContext {
    private ICalculoRisco estrategia;
    private RiscoParameters params;

    public RiscoContext(ICalculoRisco estrategia, RiscoParameters params) {
        this.estrategia = estrategia;
        this.params = params;
    }

    public void setEstrategia(ICalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public ICalculoRisco getEstrategia() {
        return estrategia;
    }

    public void setParams(RiscoParameters params) {
        this.params = params;
    }

    public RiscoParameters getParams() {
        return params;
    }

    public String executarCalculo() {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia definida.");
        }
        return estrategia.calcular(params);
    }
}
