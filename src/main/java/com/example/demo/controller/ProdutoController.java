package com.example.demo.controller;

import com.example.demo.dto.InserirAtualizarProdutoDTO;
import com.example.demo.model.Produto;
import com.example.demo.service.ProdutoService;
import com.example.demo.service.ProdutoServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/produto")
@RequiredArgsConstructor
public class ProdutoController implements ProdutoControllerInterface{

    private ProdutoServiceInterface produtoService = new ProdutoService();

    @Override
    public ResponseEntity<Produto> inserirProduto(InserirAtualizarProdutoDTO produtoDTO) throws SQLException {
        return ResponseEntity.ok(produtoService.inserirProduto(produtoDTO));
    }

    @Override
    public ResponseEntity<Produto> buscarProdutoPorId(Long id) throws SQLException {
        return ResponseEntity.ok(produtoService.buscarProdutoPorId(id));
    }

    @Override
    public ResponseEntity<Produto> buscarProdutoPorNome(String nome) throws SQLException {
        return ResponseEntity.ok(produtoService.buscarProdutoPorNome(nome));
    }

    @Override
    public ResponseEntity<List<Produto>> listarProdutos() throws SQLException {
        return ResponseEntity.ok(produtoService.listarProdutos());
    }

    @Override
    public ResponseEntity<Produto> atualizarProduto(InserirAtualizarProdutoDTO produtoDTO, Long id) throws SQLException {
        return ResponseEntity.ok(produtoService.atualizarProduto(produtoDTO, id));
    }

    @Override
    public ResponseEntity<Void> deletarProduto(Long id) throws SQLException {
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> venderProduto(Long id, int quantidade) throws SQLException {
        produtoService.venderProduto(id, quantidade);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> adicionarProdutoEstoque(Long id, int quantidade) throws SQLException {
        produtoService.adicionarProdutoEstoque(id, quantidade);
        return ResponseEntity.noContent().build();
    }
}
