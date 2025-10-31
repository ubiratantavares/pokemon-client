package br.com.ust.pokemon_client.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.NotFound;

import jakarta.validation.constraints.*;

import java.time.Instant;

@Entity
@Table(name = "TB_POKEMON")
@Getter @Setter
@NoArgsConstructor
public class PokemonEntity {

    // chave primária local
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLocal;

    // Campos persistidos do PokeAPI
    @Column(unique = true)
    private int idPokeApi;

    // incluindo validações @NotNull e @Size
    @NotNull(message = "O nome é obrigatório")
    @Size(min = 1, max = 50, message = "Nome inválido")
    private String name;

    private Integer height;
    private Integer weight;
    private String firstAbility;

    // Lista de types como String CSV
    private String types;

    // Campo de rastreamento do cache
    private Instant cachedAt;

    // Campos gerenciados localmente
    private Boolean favorite= false;
    private String note;

}
