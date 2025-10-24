package com.example.sistema_vendas.controller;

import com.example.sistema_vendas.model.Produto;
import com.example.sistema_vendas.repository.ProdutoRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }
    @GetMapping
    public List<Produto> listar(){
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable long id, @RequestBody Produto produto){
        produto.setId(id);
        return repository.save(produto);
    }
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable long id){
        repository.deleteById(id);
    }
    @PostMapping
    public Produto criar(@RequestBody @Valid Produto produto){
        return repository.save(produto);
    }
}
