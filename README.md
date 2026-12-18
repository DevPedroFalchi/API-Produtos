# API de Produtos — REST com Spring Boot

API REST para cadastro e gerenciamento de produtos, desenvolvida em Java com Spring Boot. O projeto cobre um CRUD completo com validação de dados, atualização parcial (PATCH) e tratamento global de erros, seguindo uma arquitetura em camadas. Desenvolvido como exercício prático na FIAP.

## 🧰 Tecnologias

- Java 21
- Spring Boot (Web, Data JPA, Validation)
- Hibernate / JPA
- H2 Database (banco em memória)
- Lombok
- Maven

## 🏛️ Arquitetura

O projeto separa responsabilidades em camadas:

- **controller** — recebe as requisições HTTP e devolve as respostas
- **service** — regras de negócio, entre o controller e o banco
- **repository** — acesso a dados com Spring Data JPA
- **dto** — contratos de entrada (`ProdutoRequest`) e saída (`ProdutoResponse`), usando records
- **mapper** — converte entre entidade e DTOs
- **model** — a entidade JPA `Produto`
- **configurations / exceptions** — tratamento global de erros

## ▶️ Como executar

Pré-requisito: **Java 21**.

```bash
./mvnw spring-boot:run
```

Aplicação em `http://localhost:8080`.
Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb` · usuário: `sa` · senha: em branco).

## 📚 Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/api/produtos` | Lista todos os produtos |
| GET | `/api/produtos/{id}` | Busca um produto por id |
| POST | `/api/produtos` | Cria um produto |
| PUT | `/api/produtos/{id}` | Atualiza todos os dados de um produto |
| PATCH | `/api/produtos/{id}` | Atualiza parcialmente (só os campos enviados) |
| DELETE | `/api/produtos/{id}` | Remove um produto |

## 📝 Exemplo de payload

Criar / atualizar produto:
```json
{
  "nome": "Notebook",
  "preco": 3500.00,
  "quantidadeEmEstoque": 10,
  "cor": "Prata"
}
```

## ⚙️ Validações e regras

- `nome` é obrigatório; `preco` deve ser positivo; `quantidadeEmEstoque` não pode ser negativo.
- **PUT** substitui todos os campos; **PATCH** atualiza apenas os campos enviados no corpo.
- Erros retornam um JSON padronizado: `404` (não encontrado) e `400` (validação).

## 👤 Autor

**Pedro Henrique Falchi**
[LinkedIn](https://www.linkedin.com/in/pedro-falchi-4ab4b937b) · [GitHub](https://github.com/DevPedroFalchi)