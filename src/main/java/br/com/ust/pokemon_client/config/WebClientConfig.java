package br.com.ust.pokemon_client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    /**
     * Cria e configura o Bean do WebClient para a PokeAPI.
     * Este Bean será injetado em classes como PokeApiClient.
     */
    @Bean
    public WebClient pokeApiWebClient() {
        // Define as estratégias de troca para customizar o limite de buffer
        final int size = 1024 * 1024; // 1 MB
        final ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
                .build();
        return WebClient.builder()
                // Define a URL base para todas as requisições da PokeAPI
                .baseUrl("https://pokeapi.co/api/v2")

                // Configura um timeout de 10 segundos para a conexão e leitura
                .build();
    }
}
