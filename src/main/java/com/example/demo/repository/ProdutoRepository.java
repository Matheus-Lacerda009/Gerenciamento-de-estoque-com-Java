package com.example.demo.repository;

import com.example.demo.connection.Conexao;
import com.example.demo.exception.ErroAtualizacaoException;
import com.example.demo.exception.ErroExclusaoException;
import com.example.demo.exception.ErroInsercaoException;
import com.example.demo.exception.ProdutoNaoEncontradoException;
import com.example.demo.interfaces.ProdutoRepositoryInterface;
import com.example.demo.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepository implements ProdutoRepositoryInterface {

    @Override
    public Produto inserirProduto(Produto produto) throws SQLException{
        final String sql = "insert into com.example.demo.main.java.com.example.demo.Estoque(nome, preco, quantidade) values (?, ?, ?);";

        try(
                Connection conexao = Conexao.conectando();
                PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ){

            declaracaoPreparada.setString(1, produto.getNome());
            declaracaoPreparada.setDouble(2, produto.getPreco());
            declaracaoPreparada.setInt(3, produto.getQuantidade());
            declaracaoPreparada.executeUpdate();

            ResultSet resultadoInsercao = declaracaoPreparada.getGeneratedKeys();

            if(resultadoInsercao.next()) {
                final Long idResultado = resultadoInsercao.getLong(1);

                produto.setId(idResultado);

                return produto;
            } else {
                throw new ErroInsercaoException("Não foi retornado nenhuma informação da inserção do produto!");
            }
        }
    }

    @Override
    public Produto buscarProdutoPorId(Long id) throws SQLException{
        final String sql = "select * from com.example.demo.main.java.com.example.demo.Estoque where id = ? and ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setLong(1, id);
            ResultSet resultadoBusca = declaracaoPreparada.executeQuery();

            if(resultadoBusca.next()) {
                final String nomeResultado = resultadoBusca.getString("nome");
                final double precoResultado = resultadoBusca.getDouble("preco");
                final int quantidadeResultado = resultadoBusca.getInt("quantidade");

                Produto produtoBusca = new Produto(
                        id,
                        nomeResultado,
                        precoResultado,
                        quantidadeResultado
                );

                return produtoBusca;
            } else {
                throw new ProdutoNaoEncontradoException("Não foi possível encontrar um produto com esse id!");
            }
        }
    }

    @Override
    public Produto buscarProdutoPorNome(String nome) throws SQLException{
        final String sql = "select * from com.example.demo.main.java.com.example.demo.Estoque where nome like ? and ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setString(1, "%" + nome + "%");
            ResultSet resultadoBusca = declaracaoPreparada.executeQuery();

            if(resultadoBusca.next()) {
                final Long idResultado = resultadoBusca.getLong("id");
                final String nomeResultado = resultadoBusca.getString("nome");
                final double precoResultado = resultadoBusca.getDouble("preco");
                final int quantidadeResultado = resultadoBusca.getInt("quantidade");

                Produto produtoBusca = new Produto(
                        idResultado,
                        nomeResultado,
                        precoResultado,
                        quantidadeResultado
                );

                return produtoBusca;
            } else {
                throw new ProdutoNaoEncontradoException("Não foi possível encontrar um produto com esse nome!");
            }
        }
    }

    @Override
    public List<Produto> listarProduto() throws SQLException{
        final String sql = "select * from com.example.demo.main.java.com.example.demo.Estoque where ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            List<Produto> produtosEstoque = new ArrayList<>();

            ResultSet resultadoBusca = declaracaoPreparada.executeQuery();

            while(resultadoBusca.next()) {
                final Long idResultado = resultadoBusca.getLong("id");
                final String nomeResultado = resultadoBusca.getString("nome");
                final double precoResultado = resultadoBusca.getDouble("preco");
                final int quantidadeResultado = resultadoBusca.getInt("quantidade");

                Produto produto = new Produto(
                        idResultado,
                        nomeResultado,
                        precoResultado,
                        quantidadeResultado
                );

                produtosEstoque.add(produto);
            }

            return produtosEstoque;
        }
    }

    @Override
    public Produto atualizarProduto(Produto produto, Long id) throws SQLException{
        final String sql = "update com.example.demo.main.java.com.example.demo.Estoque set nome = ?, preco = ?, quantidade = ? where id = ? and ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setString(1, produto.getNome());
            declaracaoPreparada.setDouble(2, produto.getPreco());
            declaracaoPreparada.setInt(3, produto.getQuantidade());
            declaracaoPreparada.setLong(4, id);
            int quantidadeDeLinhasAfetadas = declaracaoPreparada.executeUpdate();

            if(quantidadeDeLinhasAfetadas != 0) {
                produto.setId(id);
                return produto;
            } else {
                throw new ErroAtualizacaoException("Não foi retornado nenhuma informação da atualização do produto!");
            }
        }
    }

    @Override
    public void deletarProduto(Long id) throws SQLException{
        final String sql = "update com.example.demo.main.java.com.example.demo.Estoque set ativo = false where id = ? and ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setLong(1, id);
            int quantidadeDeLinhasAfetadas = declaracaoPreparada.executeUpdate();

            if(quantidadeDeLinhasAfetadas == 0) {
                throw new ErroExclusaoException("Não foi retornado nenhuma informação da exclusão do produto!");
            }

        }
    }

    @Override
    public void venderProduto(Long id, int quantidade) throws SQLException{
        final String sql = "update com.example.demo.main.java.com.example.demo.Estoque set quantidade = quantidade - ? where id = ? and ativo = true and quantidade >= ?;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setInt(1, quantidade);
            declaracaoPreparada.setLong(2, id);
            declaracaoPreparada.setInt(3, quantidade);
            int quantidadeDeLinhasAfetadas = declaracaoPreparada.executeUpdate();

            if(quantidadeDeLinhasAfetadas == 0) {
                throw new ErroAtualizacaoException("Não foi retornado nenhuma informação da venda do produto!");
            }
        }
    }

    @Override
    public void adicionarProdutoEstoque(Long id, int quantidade) throws SQLException{
        final String sql = "update com.example.demo.main.java.com.example.demo.Estoque set quantidade = quantidade + ? where id = ? and ativo = true;";

        try(
            Connection conexao = Conexao.conectando();
            PreparedStatement declaracaoPreparada = conexao.prepareStatement(sql)
        ){

            declaracaoPreparada.setInt(1, quantidade);
            declaracaoPreparada.setLong(2, id);
            int quantidadeDeLinhasAfetadas = declaracaoPreparada.executeUpdate();

            if(quantidadeDeLinhasAfetadas == 0) {
                throw new ErroAtualizacaoException("Não foi retornado nenhuma informação da adição do produto!");
            }
        }
    }
}
