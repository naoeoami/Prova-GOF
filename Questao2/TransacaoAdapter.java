package Questao2;

import java.util.HashMap;

/**
 * Adapter que converte a interface moderna para a API do sistema legado.
 */
public class TransacaoAdapter implements ProcessadorTransacoes {

    private final SistemaBancarioLegado legado;

    public TransacaoAdapter(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    private int mapMoeda(String moeda) {
        String m = moeda == null ? "" : moeda.trim().toUpperCase();
        if ("USD".equals(m)) return 1;
        if ("EUR".equals(m)) return 2;
        if ("BRL".equals(m)) return 3;
        return 0;
    }

    @Override
    public RespostaModerna autorizar(String numeroCartao, double valor, String moeda) {
        HashMap<String, Object> req = new HashMap<>();
        req.put("numeroCartao", numeroCartao);
        req.put("valor", valor);
        req.put("moeda", mapMoeda(moeda));
        // campo que o legado exige
        req.put("origem", "ADAPTER_V1");

        HashMap<String, Object> legResp = legado.processarTransacao(req);
        boolean aprovado = "OK".equals(legResp.get("status"));
        String codigo = (String) legResp.get("codigoAutorizacao");
        return new RespostaModerna(aprovado, codigo);
    }
}
