package com.example.AvaliacaopraticaDW.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.AvaliacaopraticaDW.model.Venda;
public interface VendaRepository extends MongoRepository<Venda, String> {

}