package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Curso;
import com.novosiga.novosiga.service.CursoService;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FaculdadeControllerTest {

    @Test
    void exibeInformacoesComCursosCadastrados() {
        Curso curso = new Curso();
        curso.setNomeCurso("Desenvolvimento de Sistemas");
        CursoService cursoService = new CursoService() {
            @Override
            public List<Curso> findAll() {
                return List.of(curso);
            }
        };
        FaculdadeController controller = new FaculdadeController();
        ReflectionTestUtils.setField(controller, "cursoService", cursoService);

        ExtendedModelMap model = new ExtendedModelMap();
        String view = controller.informacoes(model);

        assertThat(view).isEqualTo("faculdade/informacoes");
        assertThat(model.get("cursos")).isEqualTo(List.of(curso));
    }
}
