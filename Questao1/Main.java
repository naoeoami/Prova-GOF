package Questao1;

/**
 * Demo: troca de estratégias em tempo de execução.
 */
public class Main {
    public static void main(String[] args) {
        RiscoParameters inicial = new RiscoParameters(1_200_000.0, 97.5, 7);

        ICalculoRisco var = new ValueAtRiskStrategy();
        ICalculoRisco es = new ExpectedShortfallStrategy();
        ICalculoRisco stress = new StressTestingStrategy();

        RiscoContext ctx = new RiscoContext(var, inicial);
        System.out.println(ctx.executarCalculo());

        ctx.setEstrategia(es);
        System.out.println(ctx.executarCalculo());

        ctx.setEstrategia(stress);
        System.out.println(ctx.executarCalculo());

        ctx.setParams(new RiscoParameters(600_000.0, 95.0, 3));
        System.out.println("\n--- Após ajuste de parâmetros ---");
        ctx.setEstrategia(var);
        System.out.println(ctx.executarCalculo());
        ctx.setEstrategia(es);
        System.out.println(ctx.executarCalculo());
    }
}
