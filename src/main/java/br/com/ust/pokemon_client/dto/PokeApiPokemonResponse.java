package br.com.ust.pokemon_client.dto;

import lombok.Data;
import java.util.List;

// Estrutura simplificada da PokeAPI para mapeamento
@Data
public class PokeApiPokemonResponse {
    private Integer id; // idPokeApi
    private String name;
    private Integer height;
    private Integer weight;
    private List<AbilitySlot> abilities;
    private List<TypeSlot> types;

    @Data
    public static class AbilitySlot {
        private Ability ability;
        @Data
        public static class Ability {
            private String name;
        }
    }

    @Data
    public static class TypeSlot {
        private Type type;
        @Data
        public static class Type {
            private String name;
        }
    }
}
