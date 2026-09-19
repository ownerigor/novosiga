package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Aluno;
import com.novosiga.novosiga.model.Curso;
import com.novosiga.novosiga.service.AlunoService;
import com.novosiga.novosiga.service.CursoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AlunoController.class)
class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlunoService alunoService;

    @MockitoBean
    private CursoService cursoService;

    @Test
    void listaAlunosComESemCurso() throws Exception {
        Aluno semCurso = new Aluno();
        semCurso.setIdAluno(1);
        semCurso.setNomeAluno("Ana");

        Curso curso = new Curso();
        curso.setNomeCurso("Informática");
        Aluno comCurso = new Aluno();
        comCurso.setIdAluno(2);
        comCurso.setNomeAluno("Bruno");
        comCurso.setCurso(curso);

        when(alunoService.findAll()).thenReturn(List.of(semCurso, comCurso));

        mockMvc.perform(get("/alunos/listar"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Sem curso")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Informática")));
    }
}
