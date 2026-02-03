package forcaDeCompra.api.integration.dto;

import java.util.List;

public record OmieRequest(
        String call,
        String app_key,
        String app_secret,
        List<Object> param
) {
}
