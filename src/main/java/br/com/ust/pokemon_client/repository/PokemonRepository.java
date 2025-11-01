package br.com.ust.pokemon_client.repository;

import br.com.ust.pokemon_client.model.Pokemon;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    // Para a verificação de existência/atualização (cache)
    Optional<Pokemon> findByIdPokeApi(Integer idPokeApi);
    Optional<Pokemon> findByNameIgnoreCase(String name);

    // Para a busca por tipo (requerimento: case-insensitive e busca no campo CSV)
    // O LIKE '%tipo%' é adequado para o campo CSV 'types'
    @Query("SELECT p FROM Pokemon p WHERE UPPER(p.types) LIKE UPPER(CONCAT('%', :type, '%'))")
    Page<Pokemon> findByTypeContainingIgnoreCase(String type, Pageable pageable);
}
