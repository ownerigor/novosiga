package com.novosiga.novosiga.repository;

import com.novosiga.novosiga.model.Pedido;
import com.novosiga.novosiga.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
