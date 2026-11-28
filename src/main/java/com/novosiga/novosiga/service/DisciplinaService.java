package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.model.Disciplina;
import com.novosiga.novosiga.repository.DisciplinaRepository;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository DisciplinaRepository;

    public Disciplina save(Disciplina Disciplina){
        return DisciplinaRepository.save(Disciplina);
    }

    public List<Disciplina> findAll(){
        return DisciplinaRepository.findAll();
    }

    //transacao readOnly necessaria: o professor (ManyToOne) carrega um LOB (fotoProfessor)
    @Transactional(readOnly = true)
    public List<Disciplina> buscar(String q, Integer professorId, Integer cursoId, Sort sort){
        q = (q == null) ? "" : q.trim();
        return DisciplinaRepository.buscar(q, professorId, cursoId, sort);
    }

    public void deleteById(Integer id){
        DisciplinaRepository.deleteById(id);
    }

    public Disciplina findById(Integer id){
        return DisciplinaRepository.findById(id).orElse(null);
    }
}
