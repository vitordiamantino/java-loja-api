package com.portfolio.loja.api.config;

import com.portfolio.loja.api.model.Produto;
import com.portfolio.loja.api.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciais {

    // CommandLineRunner executa automaticamente após o Spring subir
    @Bean
    public CommandLineRunner popular(ProdutoRepository repository) {
        return args -> {
            repository.save(new Produto("Notebook Dell", "Core i7, 16GB RAM, 512GB SSD", 4599.90, 10, "Eletronicos"));
            repository.save(new Produto("Mouse Logitech", "Mouse sem fio ergonômico", 189.90, 50, "Perifericos"));
            repository.save(new Produto("Teclado Mecânico", "Switch Red, RGB", 299.90, 30, "Perifericos"));
            repository.save(new Produto("Monitor 27\"", "Full HD, 144Hz, IPS", 1299.90, 15, "Eletronicos"));
            repository.save(new Produto("Cadeira Gamer", "Reclinável, suporte lombar", 899.90, 8, "Moveis"));
            System.out.println(">>> Banco populado com 5 produtos iniciais!");
        };
    }
}
