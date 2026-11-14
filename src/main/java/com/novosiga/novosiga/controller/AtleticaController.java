package com.novosiga.novosiga.controller;

import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.service.CarrinhoService;
import com.novosiga.novosiga.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/atletica")
public class AtleticaController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CarrinhoService carrinhoService;

    @GetMapping("/produtos")
    public String listarProdutos(Model model, Principal principal) {
        Usuario usuario = carrinhoService.findUsuarioByLogin(principal.getName());
        List<Produto> produtosCarrinho = carrinhoService.listarProdutos(principal.getName());

        model.addAttribute("produtos", produtoService.findAll());
        model.addAttribute("usuario", usuario);
        model.addAttribute("quantidadeCarrinho", produtosCarrinho.size());
        return "atletica/listarProdutos";
    }

    @PostMapping("/carrinho/adicionar/{id}")
    public String adicionarProduto(@PathVariable Integer id, Principal principal) {
        carrinhoService.adicionarProduto(principal.getName(), id);
        return "redirect:/atletica/produtos?adicionado";
    }

    @GetMapping("/carrinho")
    public String carrinho(Model model, Principal principal) {
        Usuario usuario = carrinhoService.findUsuarioByLogin(principal.getName());
        List<Produto> produtos = carrinhoService.listarProdutos(principal.getName());

        model.addAttribute("usuario", usuario);
        model.addAttribute("produtos", produtos);
        model.addAttribute("total", carrinhoService.calcularTotal(produtos));
        return "atletica/carrinho";
    }

    @PostMapping("/carrinho/remover/{id}")
    public String removerProduto(@PathVariable Integer id, Principal principal) {
        carrinhoService.removerProduto(principal.getName(), id);
        return "redirect:/atletica/carrinho?removido";
    }
}
