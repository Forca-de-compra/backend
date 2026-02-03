package forcaDeCompra.api.domain.repository;

import forcaDeCompra.api.domain.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Optional<Produto> findByIdOmie(Long idOmie);
}
