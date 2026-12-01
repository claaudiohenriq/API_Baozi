# 🥟 Baozi Store – API REST

## Sobre o projeto

A Baozi Store é uma API REST desenvolvida para o gerenciamento de clientes, produtos e pedidos de uma loja fictícia especializada na comercialização de pães orientais cozidos no vapor.

O projeto foi desenvolvido como atividade prática da disciplina de Desenvolvimento Web Back End, do curso de Análise e Desenvolvimento de Sistemas do Centro Universitário Internacional UNINTER.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Git e GitHub

## Funcionalidades

- Cadastro, listagem, consulta e exclusão de clientes, produtos e pedidos.
- Relacionamento entre clientes, produtos e pedidos.
- Persistência de dados em banco de dados relacional.
- Comunicação por meio de requisições HTTP e JSON.

## Arquitetura do projeto

- **Model:** representação das entidades e seus relacionamentos.
- **Repository:** acesso e persistência dos dados.
- **Controller:** recebimento e processamento das requisições HTTP.

## Entidades

### Cliente

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| clienteDesde | LocalDate |

### Produto

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| preco | BigDecimal |
| estoque | Boolean |

### Pedido

| Atributo | Tipo |
|---|---|
| id | Long |
| cliente | Cliente |
| produto | Produto |
| quantidade | Integer |

## Relacionamentos

- Cliente e Pedido (1:N): um cliente pode realizar vários pedidos.
- Produto e Pedido (1:N): um produto pode estar associado a vários pedidos.

Os relacionamentos são implementados utilizando as anotações JPA `@OneToMany`, `@ManyToOne` e `@JoinColumn`.

## Endpoints da API

URL base: `http://localhost:8080`

### Clientes

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Consultar cliente por ID |
| DELETE | /clientes/{id} | Excluir cliente |

### Produtos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto por ID |
| DELETE | /produtos/{id} | Excluir produto |

### Pedidos

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Consultar pedido por ID |
| DELETE | /pedidos/{id} | Excluir pedido |

## Exemplos de requisições

### Cadastrar cliente

POST /clientes

```json
{
    "nome": "Claudio5134303",
    "clienteDesde": "2026-11-30"
}
```

### Cadastrar produto

POST /produtos

```json
{
    "nome": "Nikuman",
    "preco": 24.90,
    "estoque": true
}
```

### Cadastrar pedido

POST /pedidos

```json
{
    "cliente": { "id": 1 },
    "produto": { "id": 2 },
    "quantidade": 2
}
```

Para cadastrar um pedido, o cliente e o produto devem estar previamente cadastrados no banco de dados. Os identificadores devem corresponder aos registros existentes.

## Códigos de resposta HTTP

| Código | Descrição |
|---|---|
| 200 OK | Requisição realizada com sucesso |
| 404 Not Found | Registro não encontrado |

## Como executar o projeto

1. Clone o repositório:

   ```bash
   git clone https://github.com/claaudiohenriq/API_Baozi.git
   ```

2. Acesse o diretório do projeto:

   ```bash
   cd API_Baozi
   ```

3. Certifique-se de possuir Java, Maven e MySQL instalados.

4. Configure a conexão com o MySQL no arquivo `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/bd_baozi?createDatabaseIfNotExist=true
   spring.datasource.username=SEU_USUARIO
   spring.datasource.password=SUA_SENHA
   spring.jpa.hibernate.ddl-auto=update
   ```

5. Execute a aplicação pela IDE ou utilizando o Maven:

   ```bash
   mvn spring-boot:run
   ```

6. Acesse os endpoints utilizando o Postman através do endereço `http://localhost:8080`.

## Testes

Os testes foram realizados utilizando o Postman, contemplando os 12 endpoints implementados na aplicação e verificando as operações de cadastro, listagem, consulta por identificador e exclusão.

## Objetivos de aprendizagem

- Desenvolvimento de APIs REST com Spring Boot.
- Utilização dos métodos HTTP.
- Mapeamento objeto-relacional (ORM).
- Relacionamento entre entidades com JPA.
- Integração com banco de dados MySQL.
- Testes de endpoints utilizando Postman.
- Versionamento de código com Git e GitHub.

## Autor

Claudio Henrique dos Santos

Graduando em Análise e Desenvolvimento de Sistemas – UNINTER.

GitHub: [claaudiohenriq](https://github.com/claaudiohenriq)

---

Projeto desenvolvido para fins acadêmicos – 2026.
