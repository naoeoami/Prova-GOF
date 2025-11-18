package Questao1;

/**
 * Parâmetros de entrada para cálculos de risco.
 * Classe imutável e leve para demonstrar compartilhamento de contexto.
 */
public final class RiscoParameters {
    private final double portfolioValue;
    private final double confidenceLevel;
    private final int horizonDays;

    public RiscoParameters(double portfolioValue, double confidenceLevel, int horizonDays) {
        this.portfolioValue = portfolioValue;
        this.confidenceLevel = confidenceLevel;
        this.horizonDays = horizonDays;
    }

    public double getPortfolioValue() {
        return portfolioValue;
    }

    public double getConfidenceLevel() {
        return confidenceLevel;
    }

    public int getHorizonDays() {
        return horizonDays;
    }

    @Override
    public String toString() {
        return String.format("Params[valor=%.2f, conf=%.2f%%, horizonte=%dd]",
                portfolioValue, confidenceLevel, horizonDays);
    }
}
