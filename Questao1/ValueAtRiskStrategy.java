package Questao1;

/**
 * Implementação alternativa de VaR (simulada).
 * Usa fórmula simplificada e mensagens diferentes para distinguir o autor.
 */
public class ValueAtRiskStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // Fórmula de demonstração: VaR proporcional à raiz do horizonte e à confiança
        double factor = Math.sqrt(Math.max(1, params.getHorizonDays())) * (params.getConfidenceLevel() / 100.0);
        double var = params.getPortfolioValue() * 0.01 * factor;
        return String.format("[VaR-sim] %.2f aplicado sobre %s", var, params.toString());
    }
}
