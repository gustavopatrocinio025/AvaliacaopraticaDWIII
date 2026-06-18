package com.example.AvaliacaopraticaDW.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.AvaliacaopraticaDW.model.Venda;
import com.example.AvaliacaopraticaDW.service.VendaService;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    @Autowired
    private VendaService vendaService;
    @PostMapping
    public Venda realizarVenda(@RequestBody Venda venda) {
        return vendaService.realizarVenda(venda);
    }
    @GetMapping
    public List<Venda> listarTodas() {
        return vendaService.listarTodas();
    }
    @GetMapping("/{id}")
    public Venda buscarPorId(@PathVariable String id) {
        return vendaService.buscarPorId(id);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        vendaService.deletar(id);
    }
}