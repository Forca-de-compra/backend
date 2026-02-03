package forcaDeCompra.api.domain.repository;

import forcaDeCompra.api.domain.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
    // Busca para saber se fazemos Insert ou Update
    Optional<Fornecedor> findByIdOmie(Long idOmie);

    // Busca para vincular o produto ao fornecedor
    Optional<Fornecedor> findByCnpj(String cnpj);
}
