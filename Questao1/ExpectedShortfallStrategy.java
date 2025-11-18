package Questao1;

/**
 * Implementação alternativa de Expected Shortfall (simulada).
 */
public class ExpectedShortfallStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // Fórmula de demonstração: ES é VaR multiplicado por um fator dependente do nível de confiança
        double base = params.getPortfolioValue() * 0.005 * params.getHorizonDays();
        double ajuste = 1.0 + (100.0 - params.getConfidenceLevel()) / 200.0;
        double es = base * ajuste;
        return String.format("[ES-sim] estimado=%.2f (%s)", es, params.toString());
    }
}
