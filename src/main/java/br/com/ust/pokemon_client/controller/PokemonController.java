package br.com.ust.pokemon_client.controller;

import br.com.ust.pokemon_client.dto.PokemonDetailDTO;
import br.com.ust.pokemon_client.dto.PokemonFavoriteDTO; // DTO Dedicado
import br.com.ust.pokemon_client.model.Pokemon;
import br.com.ust.pokemon_client.service.PokemonService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable; // Mantém o import
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
@Validated
public class PokemonController {

    private final PokemonService pokemonService;

    // POST /api/pokemon/cache/{nameOrID} (Protegido)
    @PostMapping("/cache/{nameOrID}")
    public ResponseEntity<Pokemon> cachePokemon(
            @PathVariable @Size(min = 1, max = 50) String nameOrID) {

        Pokemon cachedPokemon = pokemonService.cacheAndGetPokemon(nameOrID);
        // Usa HttpStatus.CREATED para clareza
        return ResponseEntity.status(HttpStatus.CREATED).body(cachedPokemon);
    }

    // GET /api/pokemon?page=0&size=10&sort=name,asc (Público)
    // O Spring resolve Pageable (melhor prática)
    @GetMapping
    public ResponseEntity<Page<PokemonDetailDTO>> listPokemon(Pageable pageable) {

        // Remove a criação manual de Pageable
        return ResponseEntity.ok(pokemonService.listPokemon(pageable));
    }

    // GET /api/pokemon/{idLocal} (Público)
    @GetMapping("/{idLocal}")
    public ResponseEntity<PokemonDetailDTO> getPokemonDetail(@PathVariable Long idLocal) {
        // Método curto e limpo
        return ResponseEntity.ok(pokemonService.getPokemonDetail(idLocal));
    }

    // GET /api/pokemon/search?type={typeName}&page=0&size=10 (Público)
    // O Spring resolve Pageable (melhor prática)
    @GetMapping("/search")
    public ResponseEntity<Page<PokemonDetailDTO>> searchByType(
            @RequestParam @Size(min = 1, max = 20) String type,
            Pageable pageable) { // Injeção direta de Pageable

        // Remove a criação manual de Pageable
        return ResponseEntity.ok(pokemonService.searchPokemonByType(type, pageable));
    }

    // PATCH /api/pokemon/{idLocal}/favorite (Protegido)
    @PatchMapping("/{idLocal}/favorite")
    public ResponseEntity<PokemonDetailDTO> updateFavorite(
            @PathVariable Long idLocal,
            // Usa o DTO dedicado e faz a conversão do DTO no Service
            @Valid @RequestBody PokemonFavoriteDTO updateDTO) {

        // O Service deverá ser adaptado para receber PokemonFavoriteDTO e não o DTO interno
        return ResponseEntity.ok(pokemonService.updateFavoriteAndNote(idLocal, updateDTO));
    }
}