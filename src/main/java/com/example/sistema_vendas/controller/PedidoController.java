package com.example.sistema_vendas.controller;

import com.example.sistema_vendas.model.Pedido;
import com.example.sistema_vendas.repository.PedidoRepository;
import com.example.sistema_vendas.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final PedidoRepository repository;

    public PedidoController(PedidoService service, PedidoRepository repository) {
        this.service = service;
        this.repository = repository;
    }
    @GetMapping
    public List<Pedido> listar(){
        return repository.findAll();
    }
    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido){
        return service.salvar(pedido);
    }
    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @RequestBody Pedido pedido) {
        pedido.setId(id);
        return service.salvar(pedido);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
