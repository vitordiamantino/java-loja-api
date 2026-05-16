# Loja API — REST API com Spring Boot

API RESTful de gerenciamento de produtos desenvolvida com Spring Boot, JPA e banco H2.

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/produtos` | Lista todos os produtos |
| GET | `/produtos/{id}` | Busca produto por ID |
| GET | `/produtos/categoria/{categoria}` | Filtra por categoria |
| GET | `/produtos/buscar?nome={nome}` | Busca por nome |
| POST | `/produtos` | Cria novo produto |
| PUT | `/produtos/{id}` | Atualiza produto existente |
| DELETE | `/produtos/{id}` | Remove produto |

## Tecnologias

- Java 21
- Spring Boot 3.5
- Spring Data JPA
- H2 Database (em memória)
- Maven

## Como executar

### Pré-requisitos
- JDK 21 instalado
- Maven (ou usar o `mvnw` incluso)

### Rodar
```bash
./mvnw spring-boot:run
```

O servidor sobe em `http://localhost:8080`

### Console do banco H2
Acesse `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:lojadb`
- Usuário: `sa`
- Senha: *(vazia)*

## Exemplo de requisição POST

```json
POST /produtos
{
  "nome": "Headset Gamer",
  "descricao": "7.1 Surround, USB",
  "preco": 349.90,
  "quantidade": 25,
  "categoria": "Perifericos"
}
```

## Estrutura do projeto

```
src/main/java/com/portfolio/loja/api/
├── config/
│   └── DadosIniciais.java     # Popula o banco ao iniciar
├── controller/
│   └── ProdutoController.java # Rotas HTTP
├── model/
│   └── Produto.java           # Entidade JPA
├── repository/
│   └── ProdutoRepository.java # Acesso ao banco
├── service/
│   └── ProdutoService.java    # Regras de negócio
└── Application.java
```

## Conceitos aplicados

- Arquitetura em camadas (Controller → Service → Repository)
- Injeção de dependência
- Validação de dados com Bean Validation
- Tratamento de erros com `ResponseStatusException`
- ORM com JPA/Hibernate
