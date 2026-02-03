package forcaDeCompra.api.integration.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OmieProdutoDto(
        @JsonProperty("codigo_produto") Long codigoProduto,
        @JsonProperty("codigo") String sku,
        @JsonProperty("descricao") String descricao,
        @JsonProperty("unidade") String unidade,
        @JsonProperty("valor_unitario") BigDecimal valorUnitario,
        @JsonProperty("quantidade_estoque") BigDecimal quantidadeEstoque,

        // Adicionamos este campo novo para ler o CNPJ
        @JsonProperty("recomendacoes_fiscais") RecomendacoesFiscais recomendacoesFiscais
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RecomendacoesFiscais(
            @JsonProperty("cnpj_fabricante") String cnpjFabricante
    ) {}
}
