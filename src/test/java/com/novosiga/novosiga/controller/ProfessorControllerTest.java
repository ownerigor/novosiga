package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Professor;
import com.novosiga.novosiga.service.ProfessorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProfessorController.class)
class ProfessorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProfessorService professorService;

    @Test
    void salvaCpfETelefoneFormatadosSemUltrapassarColunas() throws Exception {
        mockMvc.perform(post("/professores/salvar")
                        .param("nomeProfessor", "Ana")
                        .param("cpfProfessor", "123.456.789-01")
                        .param("rgProfessor", "12.345.678-9")
                        .param("telefoneProfessor", "(11) 99999-8888")
                        .param("enderecoProfessor", "Rua A")
                        .param("graduacaoProfessor", "Letras"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/professores/listar"));

        var captor = org.mockito.ArgumentCaptor.forClass(Professor.class);
        verify(professorService).save(captor.capture());
        assertThat(captor.getValue().getCpfProfessor()).isEqualTo("12345678901");
        assertThat(captor.getValue().getRgProfessor()).isEqualTo("123456789");
        assertThat(captor.getValue().getTelefoneProfessor()).isEqualTo("11999998888");
    }

    @Test
    void entradaMaiorQueColunaMostraErroSemSalvar() throws Exception {
        mockMvc.perform(post("/professores/salvar")
                        .param("nomeProfessor", "Ana")
                        .param("cpfProfessor", "123456789012")
                        .param("rgProfessor", "123456789")
                        .param("telefoneProfessor", "11999998888")
                        .param("enderecoProfessor", "Rua A")
                        .param("graduacaoProfessor", "Letras"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("CPF deve ter no máximo 11 caracteres.")));

        verify(professorService, never()).save(any(Professor.class));
    }
}
