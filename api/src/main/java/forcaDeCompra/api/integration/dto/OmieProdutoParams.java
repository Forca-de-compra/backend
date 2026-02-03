package forcaDeCompra.api.integration.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OmieProdutoParams(
        Integer pagina,
        @JsonProperty("registros_por_pagina") Integer registrosPorPagina,
        @JsonProperty("apenas_importado_api") String apenasImportadoApi,
        @JsonProperty("filtrar_apenas_omiepdv") String filtrarApenasOmiePdv
) {
}
