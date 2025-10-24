package com.example.sistema_vendas.service;

import com.example.sistema_vendas.model.Pedido;
import com.example.sistema_vendas.model.ItemPedido;
import com.example.sistema_vendas.repository.PedidoRepository;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido salvar(Pedido pedido){
        double total = 0.0;
        for (ItemPedido item : pedido.getItens()){
            item.setPedido(pedido);
            total += item.getPrecoUnitario() * item.getQuantidade();
        }
        pedido.setTotal(total);
        return pedidoRepository.save(pedido);
    }

}
