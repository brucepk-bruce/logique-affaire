package com.foodie.business_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

/**
 * Configuration CORS pour autoriser les requêtes depuis Angular
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // Autoriser ces origines (Angular dev + prod)
        configuration.setAllowedOrigins(Arrays.asList(
                "http://localhost:4200",                      // Angular développement
                "https://foodie-delivery.web.app",            // Angular production Firebase
                "https://foodie-delivery.firebaseapp.com"     // Alternative Firebase
        ));

        // Autoriser ces méthodes HTTP
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Autoriser tous les headers
        configuration.setAllowedHeaders(Arrays.asList("*"));

        // Permettre les credentials
        configuration.setAllowCredentials(true);

        // Appliquer à tous les endpoints
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}