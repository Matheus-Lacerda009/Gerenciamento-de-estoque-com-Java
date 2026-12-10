package com.example.demo.controller;

import com.example.demo.dto.InserirAtualizarProdutoDTO;
import com.example.demo.model.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.SQLException;
import java.util.List;

public interface ProdutoControllerInterface {
    ResponseEntity<Produto> inserirProduto(@RequestBody InserirAtualizarProdutoDTO produtoDTO) throws SQLException;

    ResponseEntity<Produto> buscarProdutoPorId(@PathVariable Long id) throws SQLException;

    ResponseEntity<Produto> buscarProdutoPorNome(@RequestParam String nome) throws SQLException;

    ResponseEntity<List<Produto>> listarProdutos() throws SQLException;

    ResponseEntity<Produto> atualizarProduto(@RequestBody InserirAtualizarProdutoDTO produtoDTO, @PathVariable Long id) throws SQLException;

    ResponseEntity<Void> deletarProduto(@PathVariable Long id) throws SQLException;

    ResponseEntity<Void> venderProduto(@PathVariable Long id, @RequestBody int quantidade) throws SQLException;

    ResponseEntity<Void> adicionarProdutoEstoque(@PathVariable Long id, @RequestBody int quantidade) throws SQLException;
}
