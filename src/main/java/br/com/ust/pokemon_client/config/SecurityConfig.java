package br.com.ust.pokemon_client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desabilita CSRF para APIs REST
                .csrf(AbstractHttpConfigurer::disable)

                // Configura a autorização de requisições
                .authorizeHttpRequests(authorize -> authorize
                                // URLs Públicas (H2 console, endpoints de autenticação, etc.)
                                //.requestMatchers("/h2-console/**").permitAll()
                        .anyRequest().authenticated()
                )

                // Habilita autenticação OAuth2 Resource Server (para JWT)
                //.oauth2ResourceServer(oauth2 -> oauth2.jwt(withDefaults()))

                // Habilita autenticação HTTP Basic
                .httpBasic(withDefaults());

        // Habilita frame options para o H2 console (CORREÇÃO DA SINTAXE)
        http.headers(headers -> headers
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
        );

        return http.build();
    }
}
