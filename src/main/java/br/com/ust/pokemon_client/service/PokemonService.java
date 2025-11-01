package br.com.ust.pokemon_client.service;

import br.com.ust.pokemon_client.client.PokeApiClient;
import br.com.ust.pokemon_client.dto.PokeApiPokemonResponse;
import br.com.ust.pokemon_client.dto.PokemonDetailDTO;
import br.com.ust.pokemon_client.dto.PokemonFavoriteDTO; // DTO usado no Controller e Service
import br.com.ust.pokemon_client.mapper.PokemonMapper;
import br.com.ust.pokemon_client.model.Pokemon;
import br.com.ust.pokemon_client.repository.PokemonRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable; // Adicionado para os métodos de listagem
import org.springframework.data.domain.Page; // Adicionado para os métodos de listagem
import org.springframework.data.domain.PageImpl; // Adicionado para os métodos de listagem
import org.springframework.data.domain.Pageable; // Adicionado para os métodos de listagem
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List; // Adicionado para o listPokemon
import java.util.Optional;
import java.util.stream.Collectors; // Adicionado para os métodos de listagem

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final PokeApiClient pokeApiClient;
    private final PokemonMapper pokemonMapper;

    @Value("${app.cache.pokemon.name}")
    private String pokemonCacheName;

    // 1. Endpoint de importação/cache
    @Transactional
    @CacheEvict(value = "${app.cache.pokemon.name}", allEntries = true)
    public Pokemon cacheAndGetPokemon(@NotNull String nameOrID) {

        PokeApiPokemonResponse apiResponse = pokeApiClient.fetchPokemon(nameOrID);

        Optional<Pokemon> existingPokemon = pokemonRepository.findByIdPokeApi(apiResponse.getId());
        Pokemon pokemon = existingPokemon.orElseGet(Pokemon::new);

        pokemon = pokemonMapper.mapToEntity(apiResponse, pokemon);

        return pokemonRepository.save(pokemon);
    }

    // 2. Listagem paginada (Recuperado para compilação)
    @Cacheable(value = "${app.cache.pokemon.name}", key = "{#pageable.pageNumber, #pageable.pageSize}")
    public Page<PokemonDetailDTO> listPokemon(Pageable pageable) {
        Page<Pokemon> page = pokemonRepository.findAll(pageable);

        return new PageImpl<>(
                page.getContent().stream()
                        .map(PokemonDetailDTO::fromEntity)
                        .collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    // 3. Detalhe (Recuperado para compilação)
    public PokemonDetailDTO getPokemonDetail(@NotNull Long idLocal) {
        Pokemon pokemon = pokemonRepository.findById(idLocal)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pokémon não encontrado no cache local. ID: " + idLocal));

        return PokemonDetailDTO.fromEntity(pokemon);
    }

    // 4. Busca por tipo (Recuperado para compilação)
    public Page<PokemonDetailDTO> searchPokemonByType(@NotNull String type, Pageable pageable) {
        Page<Pokemon> page = pokemonRepository.findByTypeContainingIgnoreCase(type, pageable);

        return new PageImpl<>(
                page.getContent().stream()
                        .map(PokemonDetailDTO::fromEntity)
                        .collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    // 5. Atualizar Favorite/Note
    @Transactional
    @CacheEvict(value = "${app.cache.pokemon.name}", allEntries = true)
    // Agora recebe o DTO público PokemonFavoriteDTO
    public PokemonDetailDTO updateFavoriteAndNote(@NotNull Long idLocal, PokemonFavoriteDTO updateDTO) {

        Pokemon pokemon = pokemonRepository.findById(idLocal)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pokémon não encontrado no cache local. ID: " + idLocal));

        pokemon.setFavorite(updateDTO.favorite());
        pokemon.setNote(updateDTO.note());

        return PokemonDetailDTO.fromEntity(pokemonRepository.save(pokemon));
    }
}