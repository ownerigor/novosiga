package com.novosiga.novosiga.service;

import com.novosiga.novosiga.model.ItemDoPedido;
import com.novosiga.novosiga.model.Pedido;
import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.repository.PedidoRepository;
import com.novosiga.novosiga.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public Pedido salvarPedido(Pedido pedido){
        pedido.setDataPedido(LocalDate.now());

        for(ItemDoPedido item : pedido.getItens()){
            Produto produto = produtoRepository.findById(item.getProduto().getIdProduto())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            item.setProduto(produto);

            item.setPreco(produto.getValorProduto());

            item.atualizarSubTotal();

            item.setPedido(pedido);
        }

        pedido.atualizarTotal();

        return pedidoRepository.save(pedido);
    }
}
