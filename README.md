# 🛒 Sistema de Vendas (API REST - Java + Spring Boot)

Este projeto é uma **API RESTful** desenvolvida em **Java com Spring Boot**, com o objetivo de gerenciar um **sistema de vendas**.  
A aplicação implementa operações **CRUD** completas (Create, Read, Update, Delete) para clientes, produtos e pedidos, utilizando **MySQL** como banco de dados relacional.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3+**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Lombok**
- **Maven**
- **Postman** (para testes de API)

---


---

## ⚙️ Configuração do Banco de Dados

No arquivo `application.properties`, configure seu banco MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sistema_vendas
spring.datasource.username=root
spring.datasource.password=SUASENHA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

// Crie sue banco de dados no seu terminal
CREATE DATABASE sistema_vendas;


//Endpoints da API
| Método   | Endpoint         | Descrição                     |
| -------- | ---------------- | ----------------------------- |
| `GET`    | `/clientes`      | Lista todos os clientes       |
| `POST`   | `/clientes`      | Cria um novo cliente          |
| `PUT`    | `/clientes/{id}` | Atualiza um cliente existente |
| `DELETE` | `/clientes/{id}` | Remove um cliente             |


Exemplo JSON (POST /clientes):
{
  "nome": "Lucas Viana",
  "email": "lucas@email.com"
}
📦 Produtos
| Método   | Endpoint         | Descrição                     |
| -------- | ---------------- | ----------------------------- |
| `GET`    | `/produtos`      | Lista todos os produtos       |
| `POST`   | `/produtos`      | Cria um novo produto          |
| `PUT`    | `/produtos/{id}` | Atualiza um produto existente |
| `DELETE` | `/produtos/{id}` | Exclui um produto             |

Exemplo JSON (POST /produtos):
{
  "nome": "Notebook Lenovo",
  "preco": 3999.90
}
Exemplo JSON (POST /pedidos):
{
  "cliente": { "id": 1 },
  "itens": [
    {
      "produto": { "id": 1 },
      "quantidade": 2,
      "precoUnitario": 3999.90
    }
  ]
}

//Lógica de Negócio
O Pedido é vinculado a um Cliente e contém uma lista de Itens de Pedido.
O valor total é calculado automaticamente no serviço PedidoService.
Todas as entidades são persistidas via Spring Data JPA.
