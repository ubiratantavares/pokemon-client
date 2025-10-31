package br.com.ust.pokemon_client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PokemonApiDTO {

    // Campos mínimos requeridos
    private Integer idPokeApi;
    private String name;
    private Integer height;
    private Integer weight;
    private String firstAbility;
    private String typesAsCSV;

}
