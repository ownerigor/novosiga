package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Aluno;
import com.novosiga.novosiga.service.AlunoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RelatorioController.class)
class RelatorioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlunoService alunoService;

    @Test
    void geraRelatorioDeAlunosEmPdf() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNomeAluno("Ana");
        aluno.setCpfAluno("12345678900");
        aluno.setTelefoneAluno("11999999999");

        when(alunoService.findAll()).thenReturn(List.of(aluno));

        mockMvc.perform(get("/relatorios/alunos/pdf"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/pdf"))
                .andExpect(header().string(
                        "Content-Disposition",
                        "attachment; filename=relatorioAlunos.pdf"))
                .andExpect(result -> assertTrue(
                        result.getResponse().getContentAsByteArray().length > 4));
    }
}
