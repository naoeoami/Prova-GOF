package Questao1;

/**
 * Strategy de stress testing com choque variável.
 */
public class StressTestingStrategy implements ICalculoRisco {

    @Override
    public String calcular(RiscoParameters params) {
        // choque escalar influenciado por confiança: maior confiança -> choque menor (simulação)
        double shock = 0.25 * (1.0 - params.getConfidenceLevel() / 100.0) + 0.15;
        double impacto = params.getPortfolioValue() * shock;
        return String.format("[Stress-sim] impacto=%.2f (choque=%.2f)  %s",
                impacto, shock, params.toString());
    }
}
