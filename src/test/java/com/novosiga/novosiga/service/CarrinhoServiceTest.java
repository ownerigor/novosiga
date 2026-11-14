package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.repository.ProdutoRepository;
import com.novosiga.novosiga.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class CarrinhoServiceTest {

    private CarrinhoService carrinhoService;
    private UsuarioRepository usuarioRepository;
    private ProdutoRepository produtoRepository;
    private Usuario usuario;
    private Produto produto;
    private AtomicInteger totalSalvamentos;

    @BeforeEach
    void configurar() {
        carrinhoService = new CarrinhoService();
        usuario = new Usuario();
        usuario.setLoginUsuario("ana");

        produto = new Produto();
        produto.setIdProduto(7);
        produto.setValorProduto(35.0);

        totalSalvamentos = new AtomicInteger();
        usuarioRepository = (UsuarioRepository) Proxy.newProxyInstance(
                UsuarioRepository.class.getClassLoader(),
                new Class[]{UsuarioRepository.class},
                (proxy, method, args) -> {
                    if (method.getName().equals("findByLoginUsuario")) {
                        return Optional.of(usuario);
                    }
                    if (method.getName().equals("save")) {
                        totalSalvamentos.incrementAndGet();
                        return args[0];
                    }
                    return null;
                });
        produtoRepository = (ProdutoRepository) Proxy.newProxyInstance(
                ProdutoRepository.class.getClassLoader(),
                new Class[]{ProdutoRepository.class},
                (proxy, method, args) -> method.getName().equals("findById")
                        ? Optional.of(produto)
                        : null);

        ReflectionTestUtils.setField(carrinhoService, "usuarioRepository", usuarioRepository);
        ReflectionTestUtils.setField(carrinhoService, "produtoRepository", produtoRepository);
    }

    @Test
    void adicionaProdutoAoCarrinhoDoUsuarioLogado() {
        carrinhoService.adicionarProduto("ana", 7);

        assertThat(usuario.getProdutosCarrinho()).containsExactly(produto);
        assertThat(totalSalvamentos.get()).isEqualTo(1);
    }

    @Test
    void naoDuplicaProdutoNoMesmoCarrinho() {
        usuario.getProdutosCarrinho().add(produto);

        carrinhoService.adicionarProduto("ana", 7);

        assertThat(usuario.getProdutosCarrinho()).containsExactly(produto);
        assertThat(totalSalvamentos.get()).isZero();
    }

    @Test
    void calculaTotalDosProdutos() {
        Produto outroProduto = new Produto();
        outroProduto.setValorProduto(15.5);

        assertThat(carrinhoService.calcularTotal(List.of(produto, outroProduto))).isEqualTo(50.5);
    }
}
