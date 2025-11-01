package br.com.ust.pokemon_client.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data // Lombok: gera getters, setters, toString, equals, hashCode
public class Pokemon {

    // idLocal
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // idPokeApi
    @NotNull
    private Integer idPokeApi;

    @NotNull
    private String name;

    private Integer height;

    private Integer weight;

    // Primeira ability
    private String ability;

    // Lista de types (CSV)
    private String types;

    @NotNull
    private LocalDateTime cachedAt;

    // Para o Requisito PATCH
    private Boolean favorite = false;

    private String note;
}