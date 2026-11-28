package com.novosiga.novosiga.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.service.PedidoService;

@Controller
@RequestMapping("/meus-pedidos")
public class MeusPedidosController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public String listar(Principal principal, Model model) {
        model.addAttribute("pedidos", pedidoService.listarMeusPedidos(principal.getName()));
        return "pedido/meusPedidos";
    }

    @PostMapping("/cancelar/{idPedido}")
    public String cancelar(@PathVariable Integer idPedido, Principal principal, RedirectAttributes ra) {
        try {
            pedidoService.cancelar(principal.getName(), idPedido);
            ra.addFlashAttribute("sucesso", "Pedido cancelado.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/meus-pedidos";
    }
}