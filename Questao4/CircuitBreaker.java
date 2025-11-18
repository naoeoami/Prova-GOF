package Questao4;

/**
 * Circuit breaker simples que abre após N falhas consecutivas.
 */
public class CircuitBreaker {
    private final int limite;
    private int falhas = 0;
    private boolean aberto = false;

    public CircuitBreaker(int limite) {
        this.limite = limite;
    }

    public synchronized void recordSuccess() {
        falhas = 0;
    }

    public synchronized void recordFailure() {
        falhas++;
        if (falhas >= limite) {
            aberto = true;
            System.out.println("[CircuitBreaker] Estado ABERTO após " + falhas + " falhas");
        }
    }

    public synchronized boolean isOpen() {
        return aberto;
    }

    public synchronized void reset() {
        falhas = 0;
        aberto = false;
    }
}
