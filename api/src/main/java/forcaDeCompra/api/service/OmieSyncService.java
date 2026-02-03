package forcaDeCompra.api.service;

import forcaDeCompra.api.domain.model.Fornecedor;
import forcaDeCompra.api.domain.model.Produto;
import forcaDeCompra.api.domain.repository.FornecedorRepository;
import forcaDeCompra.api.domain.repository.ProdutoRepository;
import forcaDeCompra.api.integration.client.OmieGeralClient;
import forcaDeCompra.api.integration.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OmieSyncService {

    private final OmieGeralClient omieClient;
    private final FornecedorRepository fornecedorRepository;
    private final ProdutoRepository produtoRepository;

    // Injetando as chaves do application.properties
    @Value("${omie.app-key}")
    private String appKey;

    @Value("${omie.app-secret}")
    private String appSecret;

    public OmieSyncService(OmieGeralClient omieClient, FornecedorRepository fornecedorRepository, ProdutoRepository produtoRepository) {
        this.omieClient = omieClient;
        this.fornecedorRepository = fornecedorRepository;
        this.produtoRepository = produtoRepository;
    }

    /**
     * Sincroniza Fornecedores paginando até o fim.
     */
    @Transactional
    public void sincronizarFornecedores() {
        int pagina = 1;
        int totalPaginas;

        do {
            // 1. Monta o filtro (Tag: Fornecedor)
            var filtro = new OmieClienteParams.ClientesFiltro(
                    List.of(new OmieClienteParams.TagFiltro("Fornecedor"))
            );

            // 2. Monta os parametros da pagina atual
            var params = new OmieClienteParams(
                    pagina, 50, "N", "N", filtro
            );

            // 3. Monta a Request Envelope
            var request = new OmieRequest("ListarClientes", appKey, appSecret, List.of(params));

            // 4. Chama a API
            OmieListarClientesRes response = omieClient.listarClientes(request);

            totalPaginas = response.totalDePaginas();

            // 5. Processa a lista da pagina atual
            if (response.clientes() != null) {
                for (OmieClienteDto dto : response.clientes()) {
                    salvarOuAtualizarFornecedor(dto);
                }
            }

            System.out.println("Sincronizado Fornecedores Página: " + pagina + "/" + totalPaginas);
            pagina++;

        } while (pagina <= totalPaginas);
    }

    /**
     * Sincroniza Produtos paginando até o fim.
     */
    @Transactional
    public void sincronizarProdutos() {
        int pagina = 1;
        int totalPaginas;

        do {
            var params = new OmieProdutoParams(pagina, 50, "N", "N");
            var request = new OmieRequest("ListarProdutos", appKey, appSecret, List.of(params));

            OmieListarProdutosRes response = omieClient.listarProdutos(request);
            totalPaginas = response.totalDePaginas();

            if (response.produtos() != null) {
                for (OmieProdutoDto dto : response.produtos()) {
                    salvarOuAtualizarProduto(dto);
                }
            }

            System.out.println("Sincronizado Produtos Página: " + pagina + "/" + totalPaginas);
            pagina++;

        } while (pagina <= totalPaginas);
    }

    // --- Métodos Auxiliares de Conversão e Salvamento ---

    private void salvarOuAtualizarFornecedor(OmieClienteDto dto) {
        // Tenta achar no banco pelo ID Omie
        Fornecedor fornecedor = fornecedorRepository.findByIdOmie(dto.codigoClienteOmie())
                .orElse(new Fornecedor());

        // Atualiza os dados
        fornecedor.setIdOmie(dto.codigoClienteOmie());
        fornecedor.setNome(dto.nomeFantasia() != null ? dto.nomeFantasia() : dto.razaoSocial());
        fornecedor.setCnpj(dto.cnpjCpf());
        fornecedor.setTags("Fornecedor"); // Simplificação para MVP

        fornecedorRepository.save(fornecedor);
    }

    private void salvarOuAtualizarProduto(OmieProdutoDto dto) {
        Produto produto = produtoRepository.findByIdOmie(dto.codigoProduto())
                .orElse(new Produto());

        produto.setIdOmie(dto.codigoProduto());
        produto.setSku(dto.sku());
        produto.setNome(dto.descricao());
        produto.setUnidade(dto.unidade());
        produto.setPreco(dto.valorUnitario());
        produto.setEstoque(dto.quantidadeEstoque());

        // Apenas atualiza a data se for um novo produto, ou mantém lógica de atualização
        if (produto.getId() == null) {
            produto.setDataUltimaCompra(LocalDate.now()); // Valor default inicial
        }

        // Tenta vincular ao fornecedor pelo CNPJ que vem dentro de recomendacoes_fiscais
        if (dto.recomendacoesFiscais() != null && dto.recomendacoesFiscais().cnpjFabricante() != null) {
            // Remove pontuação do CNPJ se necessário, dependendo de como você salva no banco
            // A API Omie geralmente manda formatado, então comparamos formatado ou limpamos ambos
            String cnpjLimpo = dto.recomendacoesFiscais().cnpjFabricante();

            Optional<Fornecedor> fornecedorOpt = fornecedorRepository.findByCnpj(cnpjLimpo);
            if (fornecedorOpt.isPresent()) {
                produto.setFornecedor(fornecedorOpt.get());
            } else {
                // Opcional: Logar que não achou o fornecedor para esse produto
                // System.out.println("Fornecedor não encontrado para o produto: " + dto.descricao());
            }
        }

        produtoRepository.save(produto);
    }
}
