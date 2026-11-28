package com.novosiga.novosiga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.novosiga.novosiga.model.Curso;
import com.novosiga.novosiga.model.Disciplina;
import com.novosiga.novosiga.model.Professor;
import com.novosiga.novosiga.service.CursoService;
import com.novosiga.novosiga.service.DisciplinaService;
import com.novosiga.novosiga.service.ProfessorService;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {

    @Autowired
    private DisciplinaService disciplinaService;

    @Autowired
    private ProfessorService professorService;

    @Autowired
    private CursoService cursoService;

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Disciplina disciplina) {
        disciplinaService.save(disciplina);
        return "redirect:/disciplinas/listar";
    }

    @GetMapping("/listar")
    public String listar(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Integer professorId,
            @RequestParam(required = false) Integer cursoId,
            @SortDefault(sort = "nomeDisciplina") Sort sort,
            Model model) {
        List<Disciplina> disciplinas = disciplinaService.buscar(q, professorId, cursoId, sort);
        model.addAttribute("disciplinas", disciplinas);
        model.addAttribute("professores", professorService.findAll());
        model.addAttribute("cursos", cursoService.findAll());
        model.addAttribute("q", q);
        model.addAttribute("professorId", professorId);
        model.addAttribute("cursoId", cursoId);
        return "disciplina/listarDisciplinas";
    }

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("disciplina", new Disciplina());
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        return "disciplina/formularioDisciplina";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        disciplinaService.deleteById(id);
        return "redirect:/disciplinas/listar";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Disciplina disciplina = disciplinaService.findById(id);
        model.addAttribute("disciplina", disciplina);
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        return "disciplina/formularioDisciplina";
    }

}
