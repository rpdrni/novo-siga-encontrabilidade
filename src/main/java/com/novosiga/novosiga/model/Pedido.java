package com.novosiga.novosiga.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Pedido {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idPedido;

    private LocalDate dataPedido;

    private Double totalPedido = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(length = 15)
    private StatusPedido status = StatusPedido.CARRINHO;

    //Relacionamento com o Usuário
    @ManyToOne 
    @JoinColumn(name = "idUsuario_fk")
    private Usuario usuario;

    //Relacionamento com Itens
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemDoPedido> itens = new ArrayList<>();

    public Double calcularTotal() {
        Double total = 0.0;
        if (itens != null) {
            for (ItemDoPedido item : itens) {
                if (item.getSubtotal() != null) {
                    total += item.getSubtotal();
                }
            }
        }
        return total;
    }

    public void atualizarTotal(){
        this.totalPedido = calcularTotal();
    }
}
