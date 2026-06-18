package com.example.AvaliacaopraticaDW.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; 
import com.example.AvaliacaopraticaDW.model.Produto;
import com.example.AvaliacaopraticaDW.model.Venda;
import com.example.AvaliacaopraticaDW.repository.ProdutoRepository;
import com.example.AvaliacaopraticaDW.repository.VendaRepository;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public Venda realizarVenda(Venda venda) {

        Produto produto = produtoRepository
                .findById(venda.getProdutoId())
                .orElseThrow();

        if (produto.getEstoque() < venda.getQuantidade()) {
            throw new RuntimeException("Estoque insuficiente");
        }

        produto.setEstoque(
                produto.getEstoque() - venda.getQuantidade());

        produtoRepository.save(produto);

        venda.setValorTotal(
                venda.getQuantidade() * produto.getPreco());

        return vendaRepository.save(venda);
    }
    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }
    public Venda buscarPorId(String id) {
        return vendaRepository.findById(id).orElse(null);
    }
    public void deletar(String id) {
        vendaRepository.deleteById(id);
    }
}