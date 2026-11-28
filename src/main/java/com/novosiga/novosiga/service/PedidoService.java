package com.novosiga.novosiga.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novosiga.novosiga.model.ItemDoPedido;
import com.novosiga.novosiga.model.Pedido;
import com.novosiga.novosiga.model.Produto;
import com.novosiga.novosiga.model.StatusPedido;
import com.novosiga.novosiga.model.Usuario;
import com.novosiga.novosiga.repository.PedidoRepository;
import com.novosiga.novosiga.repository.ProdutoRepository;
import com.novosiga.novosiga.repository.UsuarioRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // ---------- Usuário comum ----------

    // Devolve o carrinho aberto do usuário; se não existir, cria um vazio
    @Transactional
    public Pedido obterCarrinho(String login) {
        Usuario usuario = buscarUsuario(login);
        Pedido carrinho = pedidoRepository.findByUsuarioAndStatus(usuario, StatusPedido.CARRINHO)
                .orElseGet(() -> {
                    Pedido novo = new Pedido();
                    novo.setUsuario(usuario);
                    novo.setStatus(StatusPedido.CARRINHO);
                    return pedidoRepository.save(novo);
                });
        carrinho.getItens().size(); // carrega itens e produtos dentro da transação
        return carrinho;
    }

    // Adiciona 1 unidade; se o produto já está no carrinho, soma na quantidade
    @Transactional
    public void adicionarProduto(String login, Integer idProduto) {
        Pedido carrinho = obterCarrinho(login);
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        ItemDoPedido item = carrinho.getItens().stream()
                .filter(i -> i.getProduto().getIdProduto().equals(idProduto))
                .findFirst()
                .orElse(null);

        if (item == null) {
            item = new ItemDoPedido();
            item.setPedido(carrinho);
            item.setProduto(produto);
            item.setQuantidade(1);
            carrinho.getItens().add(item);
        } else {
            item.setQuantidade(item.getQuantidade() + 1);
        }

        recalcular(carrinho);
        pedidoRepository.save(carrinho);
    }

    // delta = +1 ou -1; se a quantidade chegar a 0, o item sai do carrinho
    @Transactional
    public void alterarQuantidade(String login, Integer idItem, int delta) {
        Pedido carrinho = obterCarrinho(login);
        ItemDoPedido item = buscarItemDoCarrinho(carrinho, idItem);

        int novaQuantidade = item.getQuantidade() + delta;
        if (novaQuantidade <= 0) {
            carrinho.getItens().remove(item);
        } else {
            item.setQuantidade(novaQuantidade);
        }

        recalcular(carrinho);
        pedidoRepository.save(carrinho);
    }

    @Transactional
    public void removerItem(String login, Integer idItem) {
        Pedido carrinho = obterCarrinho(login);
        ItemDoPedido item = buscarItemDoCarrinho(carrinho, idItem);

        carrinho.getItens().remove(item);

        recalcular(carrinho);
        pedidoRepository.save(carrinho);
    }

    // Finaliza: o carrinho vira um pedido PENDENTE ("Pedido feito")
    @Transactional
    public Pedido finalizar(String login) {
        Pedido carrinho = obterCarrinho(login);
        if (carrinho.getItens().isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }

        recalcular(carrinho);
        carrinho.setStatus(StatusPedido.PENDENTE);
        carrinho.setDataPedido(LocalDate.now());
        return pedidoRepository.save(carrinho);
    }

    // O usuário só cancela pedido dele que ainda está PENDENTE
    @Transactional
    public void cancelar(String login, Integer idPedido) {
        Usuario usuario = buscarUsuario(login);
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));

        if (!pedido.getUsuario().getIdUsuario().equals(usuario.getIdUsuario())) {
            throw new IllegalArgumentException("Pedido não encontrado");
        }
        if (pedido.getStatus() != StatusPedido.PENDENTE) {
            throw new IllegalStateException("Só é possível cancelar pedidos em andamento.");
        }

        pedido.setStatus(StatusPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarMeusPedidos(String login) {
        Usuario usuario = buscarUsuario(login);
        List<Pedido> pedidos = pedidoRepository
                .findByUsuarioAndStatusNotOrderByIdPedidoDesc(usuario, StatusPedido.CARRINHO);
        pedidos.forEach(p -> p.getItens().size());
        return pedidos;
    }

    // ---------- Adm ----------

    @Transactional(readOnly = true)
    public List<Pedido> listarTodos(String q, StatusPedido status) {
        String termo = (q == null) ? "" : q.trim().toLowerCase();

        List<Pedido> pedidos = pedidoRepository
                .findByStatusNotOrderByIdPedidoDesc(StatusPedido.CARRINHO)
                .stream()
                .filter(p -> status == null || p.getStatus() == status)
                .filter(p -> termo.isEmpty()
                        || (p.getUsuario() != null
                        && (p.getUsuario().getNomeUsuario().toLowerCase().contains(termo)
                        || p.getUsuario().getLoginUsuario().toLowerCase().contains(termo))))
                .toList();

        pedidos.forEach(p -> p.getItens().size()); // carrega itens dentro da transação
        return pedidos;
    }

    @Transactional
    public void confirmar(Integer idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado"));

        if (pedido.getStatus() != StatusPedido.PENDENTE) {
            throw new IllegalStateException("Só é possível confirmar pedidos em andamento.");
        }

        pedido.setStatus(StatusPedido.CONFIRMADO);
        pedidoRepository.save(pedido);
    }

    // ---------- Apoio ----------

    private Usuario buscarUsuario(String login) {
        return usuarioRepository.findByLoginUsuario(login)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }

    // procura o item só dentro do carrinho do próprio usuário
    private ItemDoPedido buscarItemDoCarrinho(Pedido carrinho, Integer idItem) {
        return carrinho.getItens().stream()
                .filter(i -> i.getIdItem().equals(idItem))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item não encontrado no carrinho"));
    }

    // preço atual do produto, subtotal de cada item e total do pedido
    private void recalcular(Pedido pedido) {
        for (ItemDoPedido item : pedido.getItens()) {
            item.setPreco(item.getProduto().getValorProduto());
            item.atualizarSubtotal();
        }
        pedido.atualizarTotal();
    }
}