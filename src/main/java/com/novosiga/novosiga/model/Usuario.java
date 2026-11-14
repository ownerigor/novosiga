package com.novosiga.novosiga.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idUsuario;

    @Column(nullable = false, length = 40)
    private String nomeUsuario;

    @Column(nullable = false, length = 11)
    private String cpfUsuario;

    @Column(nullable = false, length = 30)
    private String loginUsuario;

    @Column(nullable = false, length = 150)
    private String senhaUsuario;

    private String role = "ROLE_USER";

    @ManyToMany
    @JoinTable(
            name = "usuario_produto_carrinho",
            joinColumns = @JoinColumn(name = "idUsuario_fk"),
            inverseJoinColumns = @JoinColumn(name = "idProduto_fk")
    )
    private List<Produto> produtosCarrinho = new ArrayList<>();
}
