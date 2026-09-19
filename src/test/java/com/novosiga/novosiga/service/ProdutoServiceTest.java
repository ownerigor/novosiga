package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.Produto;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProdutoServiceTest {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private EntityManager entityManager;

    @Test
    @Transactional
    void salvaProdutoComFotoNoBanco() {
        Produto produto = new Produto();
        produto.setDescricaoProduto("Produto de teste");
        produto.setMarcaProduto("Marca");
        produto.setModeloProduto("Modelo");
        produto.setValorProduto(3.50);
        produto.setFotoProduto(new byte[]{1, 2, 3});
        produto.setTipoFoto("image/png");

        Produto salvo = produtoService.save(produto);
        entityManager.flush();
        entityManager.clear();

        assertThat(salvo.getIdProduto()).isNotNull();
        assertThat(produtoService.findById(salvo.getIdProduto()).getFotoProduto())
                .containsExactly(1, 2, 3);
    }
}
