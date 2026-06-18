package com.example.AvaliacaopraticaDW.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.AvaliacaopraticaDW.model.Produto;
public interface ProdutoRepository extends MongoRepository<Produto, String> {

}