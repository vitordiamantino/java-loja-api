package com.portfolio.loja.api.service;

import com.portfolio.loja.api.model.Produto;
import com.portfolio.loja.api.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service  // registra como componente gerenciado pelo Spring
public class ProdutoService {

    private final ProdutoRepository repository;

    // Injeção de dependência via construtor — Spring injeta o repository automaticamente
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto não encontrado com id: " + id));
    }

    public List<Produto> buscarPorCategoria(String categoria) {
        return repository.findByCategoria(categoria);
    }

    public List<Produto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Produto criar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto dados) {
        Produto existente = buscarPorId(id); // lança 404 se não existir
        existente.setNome(dados.getNome());
        existente.setDescricao(dados.getDescricao());
        existente.setPreco(dados.getPreco());
        existente.setQuantidade(dados.getQuantidade());
        existente.setCategoria(dados.getCategoria());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id); // garante que existe antes de deletar
        repository.deleteById(id);
    }
}
