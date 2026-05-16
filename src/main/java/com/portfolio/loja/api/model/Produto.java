package com.portfolio.loja.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity                        // diz ao JPA: "isso vira uma tabela"
@Table(name = "produtos")      // nome da tabela no banco
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto incremento
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(nullable = false)
    private String nome;

    @Size(max = 255)
    private String descricao;

    @NotNull(message = "Preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Preço deve ser maior que zero")
    @Column(nullable = false)
    private Double preco;

    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 0, message = "Quantidade não pode ser negativa")
    @Column(nullable = false)
    private Integer quantidade;

    @NotBlank(message = "Categoria é obrigatória")
    private String categoria;

    // Construtores
    public Produto() {}

    public Produto(String nome, String descricao, Double preco, Integer quantidade, String categoria) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    // Getters e Setters
    public Long getId()                    { return id; }
    public String getNome()                { return nome; }
    public void setNome(String nome)       { this.nome = nome; }
    public String getDescricao()           { return descricao; }
    public void setDescricao(String desc)  { this.descricao = desc; }
    public Double getPreco()               { return preco; }
    public void setPreco(Double preco)     { this.preco = preco; }
    public Integer getQuantidade()         { return quantidade; }
    public void setQuantidade(Integer qtd) { this.quantidade = qtd; }
    public String getCategoria()           { return categoria; }
    public void setCategoria(String cat)   { this.categoria = cat; }
}
