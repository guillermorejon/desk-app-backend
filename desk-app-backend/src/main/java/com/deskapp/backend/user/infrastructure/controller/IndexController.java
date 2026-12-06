package com.deskapp.backend.user.infrastructure.controller;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IndexController {

    @GetMapping("/index")
    public String index(@AuthenticationPrincipal OidcUser principal) {
        if (principal != null) {
            return "¡Login correcto! Bienvenido, " + principal.getFullName() + 
                   ". Tu email es: " + principal.getEmail();
        }
        return "Hola, no pareces estar logueado correctamente.";
    }
}