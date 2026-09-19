package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Produto produto,
                         @RequestParam("foto") MultipartFile foto) throws IOException {

        if (!foto.isEmpty()) {
            produto.setFotoProduto(foto.getBytes());
            produto.setTipoFoto(foto.getContentType());
        } else if (produto.getIdProduto() != null) {
            Produto produtoExistente = produtoService.findById(produto.getIdProduto());

            if (produtoExistente != null) {
                produto.setFotoProduto(produtoExistente.getFotoProduto());
                produto.setTipoFoto(produtoExistente.getTipoFoto());
            }
        }
        produtoService.save(produto);

        return "redirect:/produtos/listar";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        List<Produto> produtos = produtoService.findAll();
        model.addAttribute("produtos", produtos);

        return "produto/listarProdutos";
    }

    @GetMapping("/criar")
    public String criarForm(Model model) {
        model.addAttribute("produto", new Produto());

        return "produto/formularioProduto";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        produtoService.deleteById(id);

        return "redirect:/produtos/listar";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Produto produto = produtoService.findById(id);

        model.addAttribute("produto", produto);

        return "produto/formularioProduto";
    }

    @GetMapping("/foto/{id}")
    public ResponseEntity<byte[]> foto(@PathVariable Integer id) {
        Produto produto = produtoService.findById(id);

        if (produto == null || produto.getFotoProduto() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(produto.getTipoFoto()))
                .body(produto.getFotoProduto());
    }
}
