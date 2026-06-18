package com.example.AvaliacaopraticaDW.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.AvaliacaopraticaDW.model.Cliente;
public interface ClienteRepository extends MongoRepository<Cliente, String> {

}