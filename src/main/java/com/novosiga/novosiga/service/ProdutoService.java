package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto save(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    //transacao readOnly necessaria para ler o LOB (fotoProduto) no Postgres
    @Transactional(readOnly = true)
    public List<Produto> buscar(String q, String marca, Sort sort){
        q = (q == null) ? "" : q.trim();
        marca = (marca == null) ? "" : marca.trim();
        return produtoRepository.buscar(q, marca, sort);
    }

    public List<String> findMarcas(){
        return produtoRepository.findMarcas();
    }

    public void deleteById(Integer id){
        produtoRepository.deleteById(id);
    }

    public Produto findById(Integer id){
        return produtoRepository.findById(id).orElse(null);
    }

    public List<String> findDescricoes(){
        return produtoRepository.findDescricoes();
    }
}
