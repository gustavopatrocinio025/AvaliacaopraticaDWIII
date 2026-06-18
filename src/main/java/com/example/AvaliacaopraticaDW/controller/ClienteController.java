package com.example.AvaliacaopraticaDW.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.AvaliacaopraticaDW.model.Cliente;
import com.example.AvaliacaopraticaDW.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;
    @PostMapping
    public Cliente salvar(@RequestBody Cliente cliente) {
        return clienteService.salvar(cliente);
    }
    @GetMapping
    public List<Cliente> listarTodos() {
        return clienteService.listarTodos();
    }
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable String id) {
        return clienteService.buscarPorId(id);
    }
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable String id,
                             @RequestBody Cliente cliente) {
        return clienteService.atualizar(id, cliente);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id) {
        clienteService.deletar(id);
    }
}