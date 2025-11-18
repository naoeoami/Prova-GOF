package Questao1;

/**
 * Contrato simples para implementações de cálculo de risco.
 * Apenas uma operação exposta para manter baixo acoplamento.
 */
public interface ICalculoRisco {
    String calcular(RiscoParameters params);
}
