package com.novosiga.novosiga.service;

import java.util.List;

import com.novosiga.novosiga.dto.AlunoCursoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.model.Aluno;
import com.novosiga.novosiga.repository.AlunoRepository;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public Aluno save(Aluno aluno){
        return alunoRepository.save(aluno);
    }

    public List<Aluno> findAll(){
        return alunoRepository.findAll();
    }

    //transacao readOnly necessaria para ler o LOB (fotoAluno) no Postgres
    @Transactional(readOnly = true)
    public List<Aluno> buscar(String q, Integer cursoId, Sort sort){
        q = (q == null) ? "" : q.trim();
        return alunoRepository.buscar(q, cursoId, sort);
    }

    public void deleteById(Integer id){
        alunoRepository.deleteById(id);
    }

    public Aluno findById(Integer id){
        return alunoRepository.findById(id).orElse(null);
    }

    public List<AlunoCursoDTO> listarAlunosPorCurso(){
        return alunoRepository.listarAlunoPorCurso();
    }
}
