package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.repository.ProdutoRepository;
import com.novosiga.novosiga.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarrinhoService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public Usuario findUsuarioByLogin(String login) {
        return usuarioRepository.findByLoginUsuario(login)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<Produto> listarProdutos(String login) {
        Usuario usuario = findUsuarioByLogin(login);
        return new ArrayList<>(usuario.getProdutosCarrinho());
    }

    @Transactional
    public void adicionarProduto(String login, Integer idProduto) {
        Usuario usuario = findUsuarioByLogin(login);
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        boolean produtoJaAdicionado = usuario.getProdutosCarrinho().stream()
                .anyMatch(item -> item.getIdProduto().equals(idProduto));

        if (!produtoJaAdicionado) {
            usuario.getProdutosCarrinho().add(produto);
            usuarioRepository.save(usuario);
        }
    }

    @Transactional
    public void removerProduto(String login, Integer idProduto) {
        Usuario usuario = findUsuarioByLogin(login);
        usuario.getProdutosCarrinho().removeIf(produto -> produto.getIdProduto().equals(idProduto));
        usuarioRepository.save(usuario);
    }

    public Double calcularTotal(List<Produto> produtos) {
        return produtos.stream()
                .mapToDouble(Produto::getValorProduto)
                .sum();
    }
}
