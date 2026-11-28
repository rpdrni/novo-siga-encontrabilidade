package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/criar")
    public String criarForm(Model model){
        model.addAttribute("usuario", new Usuario());
        return "usuario/formularioUsuario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Usuario usuario, Model model) {
        if (usuarioService.loginExiste(usuario.getLoginUsuario())) {
            model.addAttribute("erro", "Este login já está em uso. Escolha outro.");
            return "usuario/formularioUsuario";
        }
        usuario.setIdUsuario(null);
        usuario.setRole("ROLE_USER");
        usuarioService.save(usuario);
        return "redirect:/login?cadastrado";
    }
}
