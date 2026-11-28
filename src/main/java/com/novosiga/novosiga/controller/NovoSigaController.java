package com.novosiga.novosiga.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/novosiga")
public class NovoSigaController {

    @GetMapping
    public String index(Authentication auth, Model model) {
        boolean logado = auth != null && auth.isAuthenticated();
        boolean admin = logado && auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        model.addAttribute("logado", logado);
        model.addAttribute("admin", admin);
        return "index";
    }
}
