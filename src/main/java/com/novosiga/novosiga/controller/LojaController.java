package com.novosiga.novosiga.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.novosiga.novosiga.service.ProdutoService;

@Controller
@RequestMapping("/loja")
public class LojaController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public String listar(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String marca,
            @SortDefault(sort = "descricaoProduto") Sort sort,
            Model model) {
        model.addAttribute("produtos", produtoService.buscar(q, marca, sort));
        model.addAttribute("marcas", produtoService.findMarcas());
        model.addAttribute("sugestoes", produtoService.findDescricoes());
        model.addAttribute("q", q);
        model.addAttribute("marca", marca);
        return "loja/listarLoja";
    }
}