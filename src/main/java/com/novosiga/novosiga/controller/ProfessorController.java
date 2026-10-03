package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Professor;
import com.novosiga.novosiga.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Professor professor, BindingResult errors){
        professor.setCpfProfessor(somenteDigitos(professor.getCpfProfessor()));
        professor.setRgProfessor(professor.getRgProfessor() == null ? "" : professor.getRgProfessor().replaceAll("[^0-9Xx]", ""));
        professor.setTelefoneProfessor(somenteDigitos(professor.getTelefoneProfessor()));

        validarTexto(professor.getNomeProfessor(), "nomeProfessor", "Nome", 50, errors);
        validarTexto(professor.getCpfProfessor(), "cpfProfessor", "CPF", 11, errors);
        validarTexto(professor.getRgProfessor(), "rgProfessor", "RG", 9, errors);
        validarTexto(professor.getTelefoneProfessor(), "telefoneProfessor", "Telefone", 14, errors);
        validarTexto(professor.getEnderecoProfessor(), "enderecoProfessor", "Endereço", 40, errors);
        validarTexto(professor.getGraduacaoProfessor(), "graduacaoProfessor", "Graduação", 50, errors);

        if (errors.hasErrors()) {
            return "professor/formularioProfessor";
        }

        professorService.save(professor);

        return "redirect:/professores/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model){
        List<Professor> professores = professorService.findAll();
        model.addAttribute("professores", professores);

        return "professor/listarProfessores";
    }

    @GetMapping("/criar")
    public String criarForm(Model model){
        model.addAttribute("professor", new Professor());

        return "professor/formularioProfessor";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id){
        professorService.deleteById(id);

        return "redirect:/professores/listar";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model){
        Professor professor = professorService.findById(id);
        model.addAttribute("professor", professor);

        return "professor/formularioProfessor";
    }

    private String somenteDigitos(String valor) {
        return valor == null ? "" : valor.replaceAll("\\D", "");
    }

    private void validarTexto(String valor, String campo, String rotulo, int tamanhoMaximo, BindingResult errors) {
        if (valor == null || valor.isBlank()) {
            errors.rejectValue(campo, "obrigatorio", rotulo + " é obrigatório.");
        } else if (valor.length() > tamanhoMaximo) {
            errors.rejectValue(campo, "tamanho", rotulo + " deve ter no máximo " + tamanhoMaximo + " caracteres.");
        }
    }
}
