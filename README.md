# Spring Boot Profissional — Exercícios 1 a 10

Projeto de estudo com as soluções dos 10 primeiros exercícios da apostila **Java Básico – Parte 7**. Os exercícios práticos usam uma API de produtos para demonstrar segurança, documentação e cache.

## Exercícios

| Nº | Tema | Solução |
| --- | --- | --- |
| 1 | Autenticação e autorização | A autenticação verifica o usuário e a senha. A autorização verifica se o usuário pode acessar um recurso, como a rota administrativa. |
| 2 | Spring Security | `SecurityFilterChain` libera `/public/**` e protege as demais rotas com HTTP Basic. |
| 3 | BCrypt | Configuração do `PasswordEncoder` e testes de `encode` e `matches`. |
| 4 | Controle de acesso | `@PreAuthorize` exige `ROLE_ADMIN` no método administrativo. |
| 5 | JWT | Um JWT assinado tem header, payload e assinatura. O header informa metadados como o algoritmo, o payload reúne as informações do token e a assinatura permite verificar sua integridade. Como o payload pode ser lido, ele deve ficar livre de senhas e outros segredos. |
| 6 | OpenAPI | `GET /api/produtos/{id}` documentado com `@Operation` e respostas `200` e `404`. |
| 7 | Docker | `Dockerfile` para executar o JAR da aplicação. |
| 8 | Docker Compose | Configuração para subir o MySQL com a base `escola`. |
| 9 | Cache | `@Cacheable` guarda o resultado de `buscarProduto(id)` em memória. |
| 10 | GitHub Actions | Workflow executa `./mvnw verify` em pushes e pull requests. |

## Estrutura do projeto

| Pacote | Responsabilidade |
| --- | --- |
| `resource` | Recebe as requisições HTTP e devolve as respostas. |
| `dto` | Define os dados que a API devolve. |
| `service` | Declara a operação de busca de produtos. |
| `service.impl` | Coordena a validação, a consulta, o mapeamento e o cache. |
| `validator` | Verifica se o ID do produto é positivo. |
| `repository` | Consulta o catálogo de produtos em memória. |
| `model` | Representa os dados de um produto. |
| `mapper` | Converte o produto em `ProdutoSaidaDto`. |

## Como rodar

Pré-requisito — JDK 17 ou superior.

No PowerShell, execute na raiz do projeto.

```powershell
$env:LAB_USER_PASSWORD = 'senha-local-aluno'
$env:LAB_ADMIN_PASSWORD = 'senha-local-admin'
.\mvnw.cmd spring-boot:run
```

A API estará disponível em `http://localhost:8080`. No Postman, use **Basic Auth** nas rotas protegidas.

| Requisição | Credenciais | Resultado esperado |
| --- | --- | --- |
| `GET /public/status` | Sem credenciais | `200 OK` |
| `GET /api/produtos/1` | `aluno` | `200 OK` |
| `GET /api/produtos/999` | `aluno` | `404 Not Found` |
| `GET /api/admin/status` | `aluno` | `403 Forbidden` |
| `GET /api/admin/status` | `admin` | `200 OK` |

O [Swagger UI](http://localhost:8080/swagger-ui/index.html) usa as mesmas credenciais.

## Testes e Docker

Para rodar os testes e gerar o JAR, execute `.\mvnw.cmd verify`. Com o JAR gerado, use `docker build -t spring-boot-exercicios .` para montar a imagem.

O MySQL é um exercício independente. Defina `MYSQL_ROOT_PASSWORD` no terminal e execute `docker compose up -d` para subir o banco.
