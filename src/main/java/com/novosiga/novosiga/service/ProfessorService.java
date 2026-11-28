package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.model.Professor;
import com.novosiga.novosiga.repository.ProfessorRepository;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository ProfessorRepository;

    public Professor save(Professor Professor){
        return ProfessorRepository.save(Professor);
    }

    public List<Professor> findAll(){
        return ProfessorRepository.findAll();
    }

    //transacao readOnly necessaria para ler o LOB (fotoProfessor) no Postgres
    @Transactional(readOnly = true)
    public List<Professor> buscar(String q, String graduacao, Sort sort){
        q = (q == null) ? "" : q.trim();
        graduacao = (graduacao == null) ? "" : graduacao.trim();
        return ProfessorRepository.buscar(q, graduacao, sort);
    }

    public List<String> findGraduacoes(){
        return ProfessorRepository.findGraduacoes();
    }

    public void deleteById(Integer id){
        ProfessorRepository.deleteById(id);
    }

    public Professor findById(Integer id){
        return ProfessorRepository.findById(id).orElse(null);
    }
}
