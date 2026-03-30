package com.cursodsousa.produtosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cursodsousa.produtosapi.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
    
    List<Produto> findByNome(String nome); // cria um campo dentro da api somente para nome
}
