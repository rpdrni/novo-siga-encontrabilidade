package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.model.Curso;
import com.novosiga.novosiga.repository.CursoRepository;

@Service
public class CursoService {

    @Autowired
    private CursoRepository CursoRepository;

    public Curso save(Curso Curso){
        return CursoRepository.save(Curso);
    }

    public List<Curso> findAll(){
        return CursoRepository.findAll();
    }

    public List<Curso> buscar(String q, Sort sort){
        q = (q == null) ? "" : q.trim();
        return CursoRepository.buscar(q, sort);
    }

    public void deleteById(Integer id){
        CursoRepository.deleteById(id);
    }

    public Curso findById(Integer id){
        return CursoRepository.findById(id).orElse(null);
    }
}
