package com.novosiga.novosiga.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idPedido;

    private LocalDate dataPedido;

    private Double totalPedido;

    @ManyToOne
    @JoinColumn(name="idAluno_fk")
    private Aluno aluno;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemDoPedido> itens;

    public Double calcularTotal(){
        Double total = 0.0;
        if(itens != null){
            for(ItemDoPedido item : itens){
                total += item.getSubtotal();
            }
        }
        return total;
    }

    public void atualizarTotal(){
        this.totalPedido = calcularTotal();
    }
}
