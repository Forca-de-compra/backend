package forcaDeCompra.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_produto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long idOmie;

    private String sku;
    private String nome;
    private String unidade; // UN, CX, KG

    private BigDecimal preco; // Preço de Custo/Última compra
    private BigDecimal estoque; // Quantidade atual

    // Campos para FASE 3 (Inteligência), mas já criamos agora conforme doc técnico
    private BigDecimal giroDia = BigDecimal.ZERO;
    private BigDecimal giroSemana = BigDecimal.ZERO;
    private BigDecimal giroMes = BigDecimal.ZERO;

    private LocalDate dataUltimaCompra;

    @ManyToOne
    @JoinColumn(name = "fornecedor_id")
    private Fornecedor fornecedor;
}
