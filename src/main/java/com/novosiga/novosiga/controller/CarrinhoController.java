package com.novosiga.novosiga.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.novosiga.novosiga.service.PedidoService;

@Controller
@RequestMapping("/carrinho")
public class CarrinhoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public String ver(Principal principal, Model model) {
        model.addAttribute("carrinho", pedidoService.obterCarrinho(principal.getName()));
        return "carrinho/carrinho";
    }

    @PostMapping("/adicionar/{idProduto}")
    public String adicionar(@PathVariable Integer idProduto,
                            @RequestParam(required = false) String q,
                            @RequestParam(required = false) String marca,
                            @RequestParam(required = false) String sort,
                            Principal principal,
                            RedirectAttributes ra) {
        try {
            pedidoService.adicionarProduto(principal.getName(), idProduto);
            ra.addFlashAttribute("sucesso", "Produto adicionado ao carrinho.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        manter(ra, "q", q);
        manter(ra, "marca", marca);
        manter(ra, "sort", sort);
        return "redirect:/loja";
    }

    @PostMapping("/item/{idItem}/mais")
    public String mais(@PathVariable Integer idItem, Principal principal, RedirectAttributes ra) {
        return alterar(idItem, 1, principal, ra);
    }

    @PostMapping("/item/{idItem}/menos")
    public String menos(@PathVariable Integer idItem, Principal principal, RedirectAttributes ra) {
        return alterar(idItem, -1, principal, ra);
    }

    @PostMapping("/item/{idItem}/remover")
    public String remover(@PathVariable Integer idItem, Principal principal, RedirectAttributes ra) {
        try {
            pedidoService.removerItem(principal.getName(), idItem);
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/carrinho";
    }

    @PostMapping("/finalizar")
    public String finalizar(Principal principal, RedirectAttributes ra) {
        try {
            pedidoService.finalizar(principal.getName());
            ra.addFlashAttribute("sucesso", "Pedido feito com sucesso! Acompanhe por aqui.");
            return "redirect:/meus-pedidos";
        } catch (IllegalStateException e) {
            ra.addFlashAttribute("erro", e.getMessage());
            return "redirect:/carrinho";
        }
    }

    private String alterar(Integer idItem, int delta, Principal principal, RedirectAttributes ra) {
        try {
            pedidoService.alterarQuantidade(principal.getName(), idItem, delta);
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/carrinho";
    }

    private void manter(RedirectAttributes ra, String nome, String valor) {
        if (StringUtils.hasText(valor)) {
            ra.addAttribute(nome, valor);
        }
    }
}