package com.example.demo;

import com.example.demo.repository.ProdutoRepository;
import com.example.demo.service.ProdutoService;
import com.example.demo.view.Menu;

public class Main {
    public static void main(String[] args) {

        ProdutoRepository produtoRepository = new ProdutoRepository();

        ProdutoService produtoService = new ProdutoService(produtoRepository);

        Menu menu = new Menu(produtoService);
        menu.iniciar();
    }
}