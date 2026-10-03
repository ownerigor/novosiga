package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuario/formularioUsuario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Usuario usuario, Model model) {
        if (estaEmBranco(usuario.getNomeUsuario())
                || estaEmBranco(usuario.getCpfUsuario())
                || estaEmBranco(usuario.getLoginUsuario())
                || estaEmBranco(usuario.getSenhaUsuario())) {
            model.addAttribute("erro", "Preencha todos os campos obrigatórios.");
            return "usuario/formularioUsuario";
        }

        if (!usuario.getCpfUsuario().trim().matches("\\d{11}")) {
            model.addAttribute("erro", "Informe um CPF com 11 números.");
            return "usuario/formularioUsuario";
        }

        if (usuario.getNomeUsuario().trim().length() > 40
                || usuario.getLoginUsuario().trim().length() > 30
                || usuario.getSenhaUsuario().length() > 72) {
            model.addAttribute("erro", "Um ou mais campos excedem o tamanho permitido.");
            return "usuario/formularioUsuario";
        }

        if (usuarioService.loginJaCadastrado(usuario.getLoginUsuario())) {
            model.addAttribute("erro", "Este usuário já está cadastrado.");
            return "usuario/formularioUsuario";
        }

        if (usuarioService.cpfJaCadastrado(usuario.getCpfUsuario())) {
            model.addAttribute("erro", "Este CPF já está cadastrado.");
            return "usuario/formularioUsuario";
        }

        usuarioService.save(usuario);
        return "redirect:/login";
    }

    private boolean estaEmBranco(String valor) {
        return valor == null || valor.isBlank();
    }
}
