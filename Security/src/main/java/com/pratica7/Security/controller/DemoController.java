package com.pratica7.Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    
    @GetMapping("/public")
    public String publico() {
        return "Acesso público, qualquer um pode fazer isso!";
    }

    @GetMapping("/user")
    public String usuario() {
        return "Acesso autenticado, apenas usuários logados podem ver isso!";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Acesso restrito a administratores.";
    }
}
