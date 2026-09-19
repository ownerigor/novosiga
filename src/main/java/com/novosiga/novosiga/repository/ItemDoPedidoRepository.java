package com.novosiga.novosiga.repository;

import com.novosiga.novosiga.model.ItemDoPedido;
import com.novosiga.novosiga.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemDoPedidoRepository extends JpaRepository<ItemDoPedido, Integer> {
}
