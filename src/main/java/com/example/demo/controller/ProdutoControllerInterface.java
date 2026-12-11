package com.example.demo.controller;

import com.example.demo.dto.InserirAtualizarProdutoDTO;
import com.example.demo.model.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

public interface ProdutoControllerInterface {
    @PostMapping
    ResponseEntity<Produto> inserirProduto(@RequestBody InserirAtualizarProdutoDTO produtoDTO) throws SQLException;

    @GetMapping("/id/{id}")
    ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id) throws SQLException;

    @GetMapping("/nome/{nome}")
    ResponseEntity<Produto> buscarProdutoPorNome(@PathVariable String nome) throws SQLException;

    @GetMapping
    ResponseEntity<List<Produto>> listarProdutos() throws SQLException;

    @PutMapping("/{id}")
    ResponseEntity<Produto> atualizarProduto(@RequestBody InserirAtualizarProdutoDTO produtoDTO, @PathVariable Long id) throws SQLException;

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deletarProduto(@PathVariable Long id) throws SQLException;

    @PutMapping("/vender/{id}")
    ResponseEntity<Void> venderProduto(@PathVariable Long id, @RequestBody int quantidade) throws SQLException;

    @PutMapping("/comprar/{id}")
    ResponseEntity<Void> adicionarProdutoEstoque(@PathVariable Long id, @RequestBody int quantidade) throws SQLException;
}
