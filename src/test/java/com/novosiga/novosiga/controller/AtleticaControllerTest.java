package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.service.CarrinhoService;
import com.novosiga.novosiga.service.ProdutoService;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.test.util.ReflectionTestUtils;

import java.security.Principal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AtleticaControllerTest {

    @Test
    void listaProdutosComUsuarioEQuantidadeDoCarrinho() {
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario("Ana Silva");
        Produto produto = new Produto();
        produto.setIdProduto(1);
        Principal principal = () -> "ana";

        ProdutoService produtoService = new ProdutoService() {
            @Override
            public List<Produto> findAll() {
                return List.of(produto);
            }
        };
        CarrinhoService carrinhoService = new CarrinhoService() {
            @Override
            public Usuario findUsuarioByLogin(String login) {
                return usuario;
            }

            @Override
            public List<Produto> listarProdutos(String login) {
                return List.of(produto);
            }
        };
        AtleticaController controller = new AtleticaController();
        ReflectionTestUtils.setField(controller, "produtoService", produtoService);
        ReflectionTestUtils.setField(controller, "carrinhoService", carrinhoService);

        ExtendedModelMap model = new ExtendedModelMap();
        String view = controller.listarProdutos(model, principal);

        assertThat(view).isEqualTo("atletica/listarProdutos");
        assertThat(model.get("usuario")).isEqualTo(usuario);
        assertThat(model.get("quantidadeCarrinho")).isEqualTo(1);
        assertThat(model.get("produtos")).isEqualTo(List.of(produto));
    }
}
