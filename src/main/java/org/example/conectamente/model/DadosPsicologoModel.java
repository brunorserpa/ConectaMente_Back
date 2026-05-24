package org.example.conectamente.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "dados_psicologo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DadosPsicologoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", referencedColumnName = "id", unique = true, nullable = false)
    private UsuarioModel usuario;

    @Column(nullable = false, unique = true)
    private String crp;

    @Column(columnDefinition = "TEXT")
    private String biografia;

    @Column(nullable = false)
    private BigDecimal preco;

    private boolean epsiVerificado = false;

    @ManyToMany
    @JoinTable(
            name = "psicologo_especialidade",
            joinColumns = @JoinColumn(name = "psicologo_id"),
            inverseJoinColumns = @JoinColumn(name = "especialidade_id")
    )
    private List<EspecialidadeModel> especialidades;
}