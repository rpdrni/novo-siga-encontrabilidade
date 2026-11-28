package com.novosiga.novosiga.repository;

import com.novosiga.novosiga.model.StatusPedido;
import com.novosiga.novosiga.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import com.novosiga.novosiga.model.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    // o carrinho aberto do usuário
    Optional<Pedido> findByUsuarioAndStatus(Usuario usuario, StatusPedido status);

    // meus pedidos
    List<Pedido> findByUsuarioAndStatusNotOrderByIdPedidoDesc(Usuario usuario, StatusPedido status);

    // lista de pedidos do adm
    List<Pedido> findByStatusNotOrderByIdPedidoDesc(StatusPedido status);
}
