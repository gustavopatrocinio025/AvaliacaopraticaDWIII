package com.example.AvaliacaopraticaDW.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.AvaliacaopraticaDW.model.Produto;
import com.example.AvaliacaopraticaDW.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;
    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return produtoService.salvar(produto);
    }
    @GetMapping
    public List<Produto> listarTodos() {
        return produtoService.listarTodos();
    }
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable String id) {
        return produtoService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable String id,
                             @RequestBody Produto produto) {
        return produtoService.atualizar(id, produto);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        produtoService.deletar(id);
    }
}   