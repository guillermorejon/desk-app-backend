package com.deskapp.backend.user.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ByeController {

    @GetMapping("/bye")
    public String bye() {
        return "Has cerrado sesión correctamente. ¡Hasta pronto!";
    }
}