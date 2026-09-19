package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.service.ProdutoService;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProdutoController.class)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService produtoService;

    @Test
    void salvaProdutoComFoto() throws Exception {
        MockMultipartFile foto = new MockMultipartFile("foto", "produto.png", "image/png", new byte[]{1, 2, 3});

        mockMvc.perform(multipart("/produtos/salvar")
                        .file(foto)
                        .param("descricaoProduto", "Caneta")
                        .param("marcaProduto", "Marca")
                        .param("modeloProduto", "Azul")
                        .param("valorProduto", "3.50"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/produtos/listar"));

        org.mockito.ArgumentCaptor<Produto> captor = org.mockito.ArgumentCaptor.forClass(Produto.class);
        verify(produtoService).save(captor.capture());
        assertThat(captor.getValue().getDescricaoProduto()).isEqualTo("Caneta");
        assertThat(captor.getValue().getFotoProduto()).containsExactly(1, 2, 3);
        assertThat(captor.getValue().getTipoFoto()).isEqualTo("image/png");
    }

    @Test
    void salvaProdutoSemFoto() throws Exception {
        mockMvc.perform(multipart("/produtos/salvar")
                        .file(new MockMultipartFile("foto", new byte[0]))
                        .param("descricaoProduto", "Caneta")
                        .param("marcaProduto", "Marca")
                        .param("modeloProduto", "Azul")
                        .param("valorProduto", "3.50"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/produtos/listar"));

        org.mockito.ArgumentCaptor<Produto> captor = org.mockito.ArgumentCaptor.forClass(Produto.class);
        verify(produtoService).save(captor.capture());
        assertThat(captor.getValue().getFotoProduto()).isNull();
    }

    @Test
    void editarSemNovaFotoPreservaFotoAnterior() throws Exception {
        Produto existente = new Produto();
        existente.setFotoProduto(new byte[]{4, 5});
        existente.setTipoFoto("image/jpeg");
        when(produtoService.findById(7)).thenReturn(existente);

        mockMvc.perform(multipart("/produtos/salvar")
                        .file(new MockMultipartFile("foto", new byte[0]))
                        .param("idProduto", "7")
                        .param("descricaoProduto", "Caneta")
                        .param("marcaProduto", "Marca")
                        .param("modeloProduto", "Azul")
                        .param("valorProduto", "3.50"))
                .andExpect(status().is3xxRedirection());

        org.mockito.ArgumentCaptor<Produto> captor = org.mockito.ArgumentCaptor.forClass(Produto.class);
        verify(produtoService).save(captor.capture());
        assertThat(captor.getValue().getFotoProduto()).containsExactly(4, 5);
        assertThat(captor.getValue().getTipoFoto()).isEqualTo("image/jpeg");
    }

    @Test
    void erroAoSalvarNaoFingeSucesso() throws Exception {
        when(produtoService.save(any(Produto.class))).thenThrow(new IllegalStateException("Falha no banco"));

        assertThrows(ServletException.class, () ->
                mockMvc.perform(multipart("/produtos/salvar")
                        .file(new MockMultipartFile("foto", new byte[0]))
                        .param("descricaoProduto", "Caneta")
                        .param("marcaProduto", "Marca")
                        .param("modeloProduto", "Azul")
                        .param("valorProduto", "3.50")));
    }
}
