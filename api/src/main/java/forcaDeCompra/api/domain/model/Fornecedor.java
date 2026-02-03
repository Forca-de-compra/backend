package forcaDeCompra.api.domain.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_fornecedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Fornecedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Long idOmie; // ID interno do Omie

    private String nome;

    @Column(unique = true)
    private String cnpj;

    // Podemos salvar as tags como string separada por vírgula ou tabela auxiliar
    // Para MVP, String resolve.
    private String tags;
}
