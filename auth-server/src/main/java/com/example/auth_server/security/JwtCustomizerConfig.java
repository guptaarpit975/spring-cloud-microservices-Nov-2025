package com.example.auth_server.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;

@Configuration
public class JwtCustomizerConfig {

    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> tokenCustomizer() {
        return context -> {
            // Add scopes to access token
            if (context.getTokenType().getValue().equals("access_token")) {
                context.getClaims().claim("scope", context.getAuthorizedScopes());
            }
        };
    }
}
