package com.novosiga.novosiga.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ItemDoPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idItem;

    private Integer quantidade;

    private Double preco;

    private Double subtotal;

    @ManyToOne
    @JoinColumn(name = "idPedido_fk")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "idProduto_fk")
    private Produto produto;

    public Double calcularSubTotal(){
        return quantidade * preco;
    }

    public void atualizarSubTotal(){
        this.subtotal = calcularSubTotal();
    }
}
