package br.com.ust.pokemon_client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching // Recomendado para habilitar o módulo de caching
public class PokemonClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(PokemonClientApplication.class, args);
    }
}
