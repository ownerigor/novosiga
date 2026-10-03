package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario save(Usuario usuario) {
        usuario.setIdUsuario(null);
        usuario.setRole("ROLE_USER");
        usuario.setNomeUsuario(usuario.getNomeUsuario().trim());
        usuario.setCpfUsuario(usuario.getCpfUsuario().trim());
        usuario.setLoginUsuario(usuario.getLoginUsuario().trim());
        usuario.setSenhaUsuario(passwordEncoder.encode(usuario.getSenhaUsuario()));
        return usuarioRepository.save(usuario);
    }

    public boolean loginJaCadastrado(String login) {
        return usuarioRepository.existsByLoginUsuario(login.trim());
    }

    public boolean cpfJaCadastrado(String cpf) {
        return usuarioRepository.existsByCpfUsuario(cpf.trim());
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Usuario findById(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }
}
