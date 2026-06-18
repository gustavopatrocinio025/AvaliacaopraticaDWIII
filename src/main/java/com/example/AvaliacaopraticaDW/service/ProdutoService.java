package com.example.AvaliacaopraticaDW.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.AvaliacaopraticaDW.model.Produto;
import com.example.AvaliacaopraticaDW.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;
    public Produto salvar(Produto produto) {
        return produtoRepository.save(produto);
    }
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }
    public Produto buscarPorId(String id) {
        return produtoRepository.findById(id).orElse(null);
    }

    public Produto atualizar(String id, Produto produto) {
        produto.setId(id);
        return produtoRepository.save(produto);
    }
    public void deletar(String id) {
        produtoRepository.deleteById(id);
    }
}