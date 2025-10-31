package br.com.ust.pokemon_client.client;

import br.com.ust.pokemon_client.dto.PokeApiPokemonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

@Component
@RequiredArgsConstructor
public class PokeApiClient {

    // O WebClient injetado do WebClientConfig
    private final WebClient pokeApiWebClient;

    /**
     * Busca um Pokémon na PokeAPI pelo nome ou ID.
     * @param nameOrID Nome ou ID do Pokémon.
     * @return O PokeApiPokemonResponse bruto.
     */
    public PokeApiPokemonResponse fetchPokemon(String nameOrID) {
        return pokeApiWebClient.get()
                .uri("/pokemon/{nameOrID}", nameOrID.toLowerCase())
                .retrieve()
                // Única responsabilidade: Tratar erros HTTP da API externa
                .onStatus(status -> status.is4xxClientError(),
                        clientResponse -> { throw new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Pokémon não encontrado na PokeAPI."); })
                .bodyToMono(PokeApiPokemonResponse.class)
                .block(); // Bloqueia para ser síncrono no Service
    }
}