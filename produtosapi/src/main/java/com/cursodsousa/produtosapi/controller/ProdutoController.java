package com.cursodsousa.produtosapi.controller;

import com.cursodsousa.produtosapi.model.Produto;
import com.cursodsousa.produtosapi.repository.ProdutoRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("produtos") 
public class ProdutoController {
        
    private ProdutoRepository produtoRepository;
    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        System.out.println("Produto salvo: " + produto);

        var id = UUID.randomUUID().toString();
        produto.setId(id);

        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto obteProdutoo(@PathVariable String id) {
        Optional<Produto> produto = produtoRepository.findById(id); // produtando o produto por id 
        return produto.isPresent() ? produto.get() : null; // verificando se o produto existe, se sim retorna o produto, se não retorna null
    }

    @DeleteMapping("/{id}")
    public void deletarproduto(@PathVariable String id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizarProduto(
        @PathVariable String id,
            @RequestBody Produto produto) {
        produto.setId(id);
        produtoRepository.save(produto);

    }
    
    @GetMapping("/todos")
    public List<Produto> obterTodosProdutos() {
        return produtoRepository.findAll();
    }

    @GetMapping
    public List<Produto> buscar(@RequestParam("nome") String nome) {
        return produtoRepository.findByNome(nome);
    }

}
