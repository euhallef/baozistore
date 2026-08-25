# Baozi Store - API REST

Trabalho de Desenvolvimento Web Back-End (UNINTER) - API REST simples para a
Baozi Store, feita com **Java + Spring Boot + Spring Data JPA**.

## Tecnologias

- Java 17
- Spring Boot 3.3.4 (Web, Data JPA, Validation)
- H2 (banco relacional em arquivo, padrao) — ou MySQL, se preferir
- Maven

## Estrutura do projeto

```
src/main/java/com/uninter/baozistore/
├── BaoziStoreApplication.java
├── model/          -> Cliente, Produto, Pedido (entidades JPA)
├── repository/      -> ClienteRepository, ProdutoRepository, PedidoRepository
├── dto/              -> PedidoRequestDTO, PedidoResponseDTO
├── controller/       -> ClienteController, ProdutoController, PedidoController
└── exception/        -> ResourceNotFoundException, ApiExceptionHandler
```

## Como rodar

Pré-requisitos: JDK 17+ instalado. Não precisa instalar MySQL — por padrão o
projeto usa H2, que roda sozinho em um arquivo dentro da pasta `data/`.

**Pelo terminal (com Maven já instalado):**
```bash
mvn spring-boot:run
```

**Sem Maven instalado:** abra a pasta no IntelliJ IDEA, Eclipse ou VS Code
(com extensão Java) — a IDE baixa as dependências e roda o projeto
automaticamente ao clicar em "Run" na classe `BaoziStoreApplication`.

A API sobe em `http://localhost:8080`.

Para conferir as tabelas do banco pelo navegador: `http://localhost:8080/h2-console`
(JDBC URL: `jdbc:h2:file:./data/baozistore`, usuário `sa`, senha em branco).

### Usando MySQL em vez de H2 (opcional)

O `pom.xml` já inclui o driver do MySQL. Para usar:
1. Crie um banco MySQL local (ou deixe a própria aplicação criar).
2. Ajuste usuário/senha em `src/main/resources/application-mysql.properties`.
3. Rode com o perfil `mysql`:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.profiles=mysql
   ```

## Endpoints

| Entidade | Método | Rota                | Descrição              |
|----------|--------|----------------------|-------------------------|
| Cliente  | POST   | /api/clientes         | Criar cliente            |
| Cliente  | GET    | /api/clientes         | Listar todos              |
| Cliente  | GET    | /api/clientes/{id}    | Buscar por id             |
| Cliente  | PUT    | /api/clientes/{id}    | Atualizar (opcional)      |
| Cliente  | DELETE | /api/clientes/{id}    | Apagar                    |
| Produto  | POST   | /api/produtos         | Criar produto             |
| Produto  | GET    | /api/produtos         | Listar todos              |
| Produto  | GET    | /api/produtos/{id}    | Buscar por id             |
| Produto  | PUT    | /api/produtos/{id}    | Atualizar (opcional)      |
| Produto  | DELETE | /api/produtos/{id}    | Apagar                    |
| Pedido   | POST   | /api/pedidos           | Criar pedido (clienteId + produtoId + quantidade) |
| Pedido   | GET    | /api/pedidos           | Listar todos              |
| Pedido   | GET    | /api/pedidos/{id}      | Buscar por id             |
| Pedido   | PUT    | /api/pedidos/{id}      | Atualizar (opcional)      |
| Pedido   | DELETE | /api/pedidos/{id}      | Apagar                    |

### Exemplo de corpo (JSON)

**POST /api/clientes**
```json
{ "nome": "SeuNome123456", "clienteDesde": "2026-08-24" }
```

**POST /api/produtos**
```json
{ "nome": "Pao de carne", "preco": 8.50, "estoque": true }
```

**POST /api/pedidos**
```json
{ "clienteId": 1, "produtoId": 1, "quantidade": 3 }
```
A resposta do pedido já traz o nome do cliente, nome do produto e o valor
total calculado (preço × quantidade).

## Testando com Postman (obrigatório no trabalho)

1. Abra o Postman e importe o arquivo `postman/BaoziStore.postman_collection.json`
   (`File > Import`).
2. Antes de tudo, **edite a requisição "Criar Cliente"** e troque
   `SEU_NOME_AQUI+RU` pelo seu nome + RU (é uma exigência do enunciado).
3. Com a aplicação rodando, execute nesta ordem e capture a tela de cada uma:
   - `Cliente > Criar Cliente` (POST)
   - `Produto > Criar Produto` (POST)
   - `Pedido > Criar Pedido` (POST) — use o id do cliente/produto criados
   - `Cliente > Listar Clientes`, `Produto > Listar Produtos`, `Pedido > Listar Pedidos` (GET geral)
   - `Cliente > Buscar Cliente por ID` (GET por id)
   - Qualquer `DELETE` para mostrar a exclusão
4. Salve os prints (com a URL, o corpo enviado e a resposta visíveis) para
   colar no PDF final.

## Checklist do enunciado

- [x] Entidades JPA (Cliente, Produto, Pedido) com os campos sugeridos
- [x] Mapeamento relacional (Pedido -> Cliente e Pedido -> Produto)
- [x] Endpoints REST CRUD (POST, GET por id, GET listar, DELETE, PUT opcional)
- [x] Banco relacional (H2 por padrão, MySQL opcional)
- [x] JSON nos endpoints
- [x] Padrão MVC do Spring (model / repository / controller)
- [ ] Prints do Postman (faça você mesmo, após rodar o projeto)
- [ ] Link do repositório (suba este código no GitHub e cole o link no PDF)
