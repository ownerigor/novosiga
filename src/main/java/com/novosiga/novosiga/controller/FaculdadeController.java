package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Curso;
import com.novosiga.novosiga.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/faculdade")
public class FaculdadeController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String informacoes(Model model) {
        List<Curso> cursos = cursoService.findAll();
        model.addAttribute("cursos", cursos);
        return "faculdade/informacoes";
    }
}
