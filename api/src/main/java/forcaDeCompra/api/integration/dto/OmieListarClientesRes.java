package forcaDeCompra.api.integration.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OmieListarClientesRes(
        Integer pagina,
        @JsonProperty("total_de_paginas") Integer totalDePaginas,
        @JsonProperty("total_de_registros") Integer totalDeRegistros,
        @JsonProperty("clientes_cadastro") List<OmieClienteDto> clientes
) {
}