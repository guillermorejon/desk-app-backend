package com.deskapp.backend.user.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.web.reactive.function.client.ServletOAuth2AuthorizedClientExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
	@Bean
	
	public WebClient microsoftGraphWebClient(OAuth2AuthorizedClientManager authorizedClientManager) {
        // Este filtro coge el token de la sesion para usarlo en la llamada
        ServletOAuth2AuthorizedClientExchangeFilterFunction oauth2Client =
                new ServletOAuth2AuthorizedClientExchangeFilterFunction(authorizedClientManager);
        
        // Le decimos que por defecto use la configuración del archivo porperties
        oauth2Client.setDefaultClientRegistrationId("azure"); 

        return WebClient.builder()
                .baseUrl("https://graph.microsoft.com/v1.0")
                .apply(oauth2Client.oauth2Configuration())
                .build();
    }
}
