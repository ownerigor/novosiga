package com.novosiga.novosiga.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idProduto;

    @Column(nullable = false, length = 100)
    private String descricaoProduto;

    @Column(nullable = false, length = 50)
    private String marcaProduto;

    @Column(nullable = false, length = 50)
    private String modeloProduto;

    @Column(nullable = false, length = 50)
    private Double valorProduto;

    @Lob
    private byte[] fotoProduto;

    @Column(length = 20)
    private String tipoFoto;

    @OneToMany(mappedBy = "produto")
    private List<ItemDoPedido> itens;
}
