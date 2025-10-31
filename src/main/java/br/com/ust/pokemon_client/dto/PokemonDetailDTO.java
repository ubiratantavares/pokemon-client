package br.com.ust.pokemon_client.dto;

import br.com.ust.pokemon_client.model.Pokemon;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PokemonDetailDTO {
    private Long idLocal;
    private Integer idPokeApi;
    private String name;
    private Integer height;
    private Integer weight;
    private String ability;
    private String types; // CSV
    private LocalDateTime cachedAt;
    private Boolean favorite;
    private String note;

    public static PokemonDetailDTO fromEntity(Pokemon pokemon) {
        return PokemonDetailDTO.builder()
                .idLocal(pokemon.getId())
                .idPokeApi(pokemon.getIdPokeApi())
                .name(pokemon.getName())
                .height(pokemon.getHeight())
                .weight(pokemon.getWeight())
                .ability(pokemon.getAbility())
                .types(pokemon.getTypes())
                .cachedAt(pokemon.getCachedAt())
                .favorite(pokemon.getFavorite())
                .note(pokemon.getNote())
                .build();
    }
}