package forcaDeCompra.api.integration.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OmieClienteDto(
        @JsonProperty("codigo_cliente_omie") Long codigoClienteOmie,
        @JsonProperty("razao_social") String razaoSocial,
        @JsonProperty("nome_fantasia") String nomeFantasia,
        @JsonProperty("cnpj_cpf") String cnpjCpf,
        List<TagDto> tags
) {
    // Record interno para mapear a tag que vem no JSON [{"tag": "Fornecedor"}]
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record TagDto(String tag) {}
}
