# PDV Supermercado POO com Spring Boot

Projeto didático para a disciplina Programação Orientada a Objetos com Banco de Dados.

## 1. Visão Geral da Aplicação

Este projeto implementa um MVP de ponto de vendas de supermercado. O foco é demonstrar Programação Orientada a Objetos integrada à persistência relacional com Spring Data JPA e banco H2 em memória.

A aplicação permite:

- cadastrar produtos perecíveis e eletrônicos;
- listar produtos;
- cadastrar clientes;
- registrar vendas;
- consultar vendas;
- validar estoque;
- calcular subtotal e total da venda;
- aplicar comportamento polimórfico para desconto por tipo de produto.

## 2. Estrutura de Pacotes

```text
br.edu.pdv
├── config          # Carga inicial de dados
├── controller      # Endpoints REST
├── dto             # Objetos de entrada da API
├── entity          # Entidades JPA e classes de domínio
├── repository      # Interfaces Spring Data JPA
└── service         # Regras de negócio
```

## 3. Modelagem de Entidades

Principais entidades:

- `Produto`: classe abstrata com dados comuns de produtos.
- `ProdutoPerecivel`: especialização de Produto com data de validade.
- `ProdutoEletronico`: especialização de Produto com meses de garantia.
- `Categoria`: agrupa produtos.
- `Cliente`: representa o comprador.
- `Funcionario`: representa o caixa.
- `Venda`: representa a operação de venda.
- `ItemVenda`: representa os produtos vendidos dentro de uma venda.

## 4. Conceitos de POO Demonstrados

### Herança

`Produto` é uma classe abstrata. `ProdutoPerecivel` e `ProdutoEletronico` herdam seus atributos e métodos comuns.

No banco relacional, a herança é mapeada com:

```java
@Inheritance(strategy = InheritanceType.JOINED)
```

Isso gera uma tabela principal para `Produto` e tabelas específicas para cada subtipo.

### Encapsulamento

Os atributos são privados. Alterações relevantes ocorrem por métodos como:

- `baixarEstoque()`;
- `reporEstoque()`;
- `alterarPreco()`;
- `adicionarItem()`.

Isso evita alteração direta e sem validação dos objetos.

### Polimorfismo

Cada subtipo de produto sobrescreve `calcularDesconto()`:

- Produto perecível: desconto se estiver próximo do vencimento.
- Produto eletrônico: desconto se possuir garantia maior ou igual a 12 meses.

### Abstração

`Produto` representa o conceito geral de produto, mas não deve ser instanciado diretamente.

### Associação

Exemplos:

- Produto possui Categoria.
- Venda possui Cliente.
- Venda possui Funcionário/Caixa.

### Composição

Venda contém seus itens. Os itens são persistidos junto com a venda por meio de `cascade = CascadeType.ALL`.

## 5. Implementação Completa

O código-fonte completo está nos diretórios `src/main/java` e `src/main/resources`.

## 6. Configuração do Banco H2

Arquivo: `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:h2:mem:pdvdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Console H2:

```text
http://localhost:8080/h2-console
```

Dados de acesso:

```text
JDBC URL: jdbc:h2:mem:pdvdb
User: sa
Password: deixar em branco
```

## 7. Endpoints REST

### Produtos

```http
GET /api/produtos
POST /api/produtos
```

### Clientes

```http
GET /api/clientes
POST /api/clientes
```

### Vendas

```http
GET /api/vendas
POST /api/vendas
```

## 8. Exemplos de Execução

### Cadastrar produto perecível

```http
POST http://localhost:8080/api/produtos
Content-Type: application/json

{
  "tipo": "PERECIVEL",
  "nome": "Iogurte Natural",
  "preco": 5.90,
  "estoque": 30,
  "categoriaId": 1,
  "dataValidade": "2026-06-01"
}
```

### Cadastrar produto eletrônico

```http
POST http://localhost:8080/api/produtos
Content-Type: application/json

{
  "tipo": "ELETRONICO",
  "nome": "Fone de Ouvido",
  "preco": 120.00,
  "estoque": 15,
  "categoriaId": 2,
  "mesesGarantia": 12
}
```

### Cadastrar cliente

```http
POST http://localhost:8080/api/clientes
Content-Type: application/json

{
  "nome": "João Pereira",
  "cpf": "99988877766"
}
```

### Registrar venda

```http
POST http://localhost:8080/api/vendas
Content-Type: application/json

{
  "clienteId": 1,
  "caixaId": 1,
  "itens": [
    {
      "produtoId": 1,
      "quantidade": 2
    },
    {
      "produtoId": 2,
      "quantidade": 1
    }
  ]
}
```

## 9. Como Executar o Projeto

Pré-requisitos:

- Java 21 instalado;
- Maven instalado;
- IDE como IntelliJ, Eclipse, VS Code ou Spring Tools.

Executar pelo terminal:

```bash
mvn spring-boot:run
```

Após iniciar, acesse:

```text
http://localhost:8080/api/produtos
http://localhost:8080/api/clientes
http://localhost:8080/api/vendas
http://localhost:8080/h2-console
```

## 10. Diagrama Mermaid

```mermaid
classDiagram
    class Categoria {
      -Long id
      -String nome
      +renomear(String novoNome)
    }

    class Produto {
      <<abstract>>
      -Long id
      -String nome
      -BigDecimal preco
      -int estoque
      +calcularDesconto()*
      +calcularPrecoFinal()
      +baixarEstoque(int quantidade)
      +reporEstoque(int quantidade)
    }

    class ProdutoPerecivel {
      -LocalDate dataValidade
      +calcularDesconto()
      +estaVencido()
    }

    class ProdutoEletronico {
      -int mesesGarantia
      +calcularDesconto()
    }

    class Cliente {
      -Long id
      -String nome
      -String cpf
    }

    class Funcionario {
      -Long id
      -String nome
      -String cargo
    }

    class Venda {
      -Long id
      -LocalDateTime dataHora
      -BigDecimal total
      +adicionarItem(ItemVenda item)
    }

    class ItemVenda {
      -Long id
      -int quantidade
      -BigDecimal precoUnitario
      -BigDecimal subtotal
    }

    Produto <|-- ProdutoPerecivel
    Produto <|-- ProdutoEletronico
    Categoria "1" --> "*" Produto
    Venda "1" --> "1" Cliente
    Venda "1" --> "1" Funcionario
    Venda "1" *-- "*" ItemVenda
    ItemVenda "*" --> "1" Produto
```

## 11. Possíveis Melhorias

- Criar DTOs de resposta para evitar retorno direto das entidades.
- Criar endpoint para categorias e funcionários.
- Adicionar autenticação básica.
- Adicionar testes unitários com JUnit.
- Adicionar testes de integração com MockMvc.
- Criar interface web com Thymeleaf ou React.
- Adicionar pagamento, cupom fiscal e formas de pagamento.
- Implementar controle de estoque mais completo.
- Migrar de H2 para PostgreSQL ou MySQL.
