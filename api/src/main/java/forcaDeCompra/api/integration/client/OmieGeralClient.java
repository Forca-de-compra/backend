package forcaDeCompra.api.integration.client;

import forcaDeCompra.api.integration.dto.OmieListarClientesRes;
import forcaDeCompra.api.integration.dto.OmieListarProdutosRes;
import forcaDeCompra.api.integration.dto.OmieRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "omie-geral", url = "https://app.omie.com.br/api/v1")
public interface OmieGeralClient {

    @PostMapping("/geral/clientes/")
    OmieListarClientesRes listarClientes(@RequestBody OmieRequest request);

    @PostMapping("/geral/produtos/")
    OmieListarProdutosRes listarProdutos(@RequestBody OmieRequest request);
}
