package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.model.StatusPedido;
import com.novosiga.novosiga.service.PedidoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping("/listar")
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) StatusPedido status,
                         Model model) {
        model.addAttribute("pedidos", pedidoService.listarTodos(q, status));
        model.addAttribute("q", q);
        model.addAttribute("statusSelecionado", status);
        model.addAttribute("statusOpcoes",
                List.of(StatusPedido.PENDENTE, StatusPedido.CONFIRMADO, StatusPedido.CANCELADO));
        return "pedido/listarPedidos";
    }

    @PostMapping("/confirmar/{idPedido}")
    public String confirmar(@PathVariable Integer idPedido, RedirectAttributes ra) {
        try {
            pedidoService.confirmar(idPedido);
            ra.addFlashAttribute("sucesso", "Pedido confirmado.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/pedidos/listar";
    }
}