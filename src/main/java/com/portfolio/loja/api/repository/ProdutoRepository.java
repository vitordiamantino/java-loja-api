package com.portfolio.loja.api.repository;

import com.portfolio.loja.api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Spring gera o SQL automaticamente pelo nome do método:
    // SELECT * FROM produtos WHERE categoria = ?
    List<Produto> findByCategoria(String categoria);

    // SELECT * FROM produtos WHERE nome LIKE %?%
    List<Produto> findByNomeContainingIgnoreCase(String nome);

    // SELECT * FROM produtos WHERE preco BETWEEN ? AND ?
    List<Produto> findByPrecoBetween(Double min, Double max);
}
