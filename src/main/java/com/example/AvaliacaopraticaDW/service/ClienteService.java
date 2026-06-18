package com.example.AvaliacaopraticaDW.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.AvaliacaopraticaDW.model.Cliente;
import com.example.AvaliacaopraticaDW.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(String id) {
        return clienteRepository.findById(id).orElse(null);
    }
    public Cliente atualizar(String id, Cliente cliente) {
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }
    public void deletar(String id) {
        clienteRepository.deleteById(id);
    }
}