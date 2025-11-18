package Questao2;

import java.util.HashMap;

/**
 * Simulação de um sistema legado que recebe um mapa de parâmetros.
 */
public class SistemaBancarioLegado {

    public HashMap<String, Object> processarTransacao(HashMap<String, Object> dados) {
        HashMap<String, Object> resposta = new HashMap<>();

        // Regra fictícia: aprovado se valor <= limite e BIN do cartão não for 0000
        double valor = (double) dados.getOrDefault("valor", 0.0);
        String cartao = (String) dados.getOrDefault("numeroCartao", "");
        boolean aprovado = valor <= 750.00 && !cartao.endsWith("0000");

        resposta.put("status", aprovado ? "OK" : "NEGADO");
        resposta.put("codigoAutorizacao", aprovado ? "LEG-" + (System.currentTimeMillis() % 10000) : null);
        return resposta;
    }
}
