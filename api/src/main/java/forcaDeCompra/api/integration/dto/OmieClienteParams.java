package forcaDeCompra.api.integration.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record OmieClienteParams(
        Integer pagina,
        @JsonProperty("registros_por_pagina") Integer registrosPorPagina,
        @JsonProperty("apenas_importado_api") String apenasImportadoApi,
        @JsonProperty("exibir_obs") String exibirObs,
        @JsonProperty("clientesFiltro") ClientesFiltro filtro
) {
    // Record interno para o filtro de tags
    public record ClientesFiltro(List<TagFiltro> tags) {}
    public record TagFiltro(String tag) {}
}