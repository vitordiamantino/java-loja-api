package com.portfolio.loja.api.controller;

import com.portfolio.loja.api.model.Produto;
import com.portfolio.loja.api.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController           // combina @Controller + @ResponseBody (retorna JSON automaticamente)
@RequestMapping("/produtos")  // prefixo de todas as rotas deste controller
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    // GET /produtos → lista todos
    @GetMapping
    public List<Produto> listarTodos() {
        return service.listarTodos();
    }

    // GET /produtos/1 → busca por ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // GET /produtos/categoria/Eletronicos
    @GetMapping("/categoria/{categoria}")
    public List<Produto> buscarPorCategoria(@PathVariable String categoria) {
        return service.buscarPorCategoria(categoria);
    }

    // GET /produtos/buscar?nome=note
    @GetMapping("/buscar")
    public List<Produto> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }

    // POST /produtos → cria novo produto
    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        Produto criado = service.criar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // PUT /produtos/1 → atualiza produto existente
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id,
                                              @Valid @RequestBody Produto produto) {
        return ResponseEntity.ok(service.atualizar(id, produto));
    }

    // DELETE /produtos/1 → remove produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }
}
