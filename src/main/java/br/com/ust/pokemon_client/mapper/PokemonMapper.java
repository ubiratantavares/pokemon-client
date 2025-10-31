package br.com.ust.pokemon_client.mapper;

import br.com.ust.pokemon_client.dto.PokeApiPokemonResponse;
import br.com.ust.pokemon_client.model.Pokemon;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Component
public class PokemonMapper {

    /**
     * Mapeia a resposta da PokeAPI para a entidade local.
     * Deve ser chamado ao criar ou atualizar a entidade no serviço.
     * @param apiResponse Resposta da PokeAPI.
     * @param entity Entidade existente ou nova a ser atualizada.
     * @return Entidade Pokemon preenchida.
     */
    public Pokemon mapToEntity(PokeApiPokemonResponse apiResponse, Pokemon entity) {
        if (apiResponse == null) {
            return entity;
        }

        // Mapeamento/Atualização
        entity.setIdPokeApi(apiResponse.getId());
        entity.setName(apiResponse.getName());
        entity.setHeight(apiResponse.getHeight());
        entity.setWeight(apiResponse.getWeight());
        entity.setCachedAt(LocalDateTime.now()); // Atualiza o timestamp do cache

        // Lógica de mapeamento de Ability
        String ability = apiResponse.getAbilities().isEmpty()
                ? null
                : apiResponse.getAbilities().get(0).getAbility().getName();
        entity.setAbility(ability);

        // Lógica de mapeamento de Types (CSV)
        String typesCsv = apiResponse.getTypes().stream()
                .map(slot -> slot.getType().getName())
                .collect(Collectors.joining(", "));
        entity.setTypes(typesCsv);

        return entity;
    }
}
