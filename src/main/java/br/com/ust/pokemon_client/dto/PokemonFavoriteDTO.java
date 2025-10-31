package br.com.ust.pokemon_client.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// DTO dedicado para receber a requisição de atualização de favorito/nota
public record PokemonFavoriteDTO(
        @NotNull(message = "O campo 'favorite' é obrigatório.")
        Boolean favorite,

        @Size(max = 255, message = "A nota não pode exceder 255 caracteres.")
        String note
) {}