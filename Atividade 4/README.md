# API de Gestão de Livros

Atividade Complementar 4 – Desenvolvimento Web III (IFSC).

API REST em **Spring Boot** com CRUD de **livros, autores e editoras**, persistência com **JPA** em MySQL (ou H2) e documentação no **Swagger**.

## O que foi aplicado

| Requisito | Onde está |
|---|---|
| Lombok | `model/` e `dto/` (`@Getter`, `@Setter`, `@Data`, `@RequiredArgsConstructor` nos services) |
| `@RequestMapping` | `controller/` (`/autores`, `/editoras`, `/livros`) |
| Jakarta Bean Validation | `dto/*RequestDTO.java` + `@Valid` nos controllers |
| Códigos HTTP | 201 + `Location` (POST), 200 (GET/PUT), 204 (DELETE), 400, 401, 404, 409 |
| Exceções personalizadas | `exception/` (`RecursoNaoEncontradoException`, `RegraDeNegocioException`, `GlobalExceptionHandler`) |
| Domain Service | `service/` (ISBN único, cálculo do preço de venda, data de cadastro, status padrão, bloqueio de exclusão) |
| DTO + ModelMapper | `dto/` + `config/ModelMapperConfig.java` |
| Swagger | `config/OpenApiConfig.java` → http://localhost:8080/swagger-ui.html |
| Distribuição e implantação | [`DEPLOY.md`](DEPLOY.md) e `Dockerfile` |
| Extra: MySQL `api_livros` | `application.properties` + [`database/api_livros.sql`](database/api_livros.sql) |
| Extra: Spring Security | `config/SecurityConfig.java` (HTTP Basic) |

## Estrutura

```
src/main/java/br/edu/ifsc/apilivros
├── config/       ModelMapper, Spring Security e Swagger
├── controller/   endpoints REST
├── dto/          dados de entrada (Request) e saída (Response)
├── exception/    exceções personalizadas e tratamento global
├── model/        entidades JPA: Autor, Editora, Livro, StatusLivro
├── repository/   interfaces JpaRepository
└── service/      regras de negócio
```

## Regras de negócio do livro

- `precoDeVenda` não é enviado: `calcularPrecoVenda()` faz **custo × (1 + margem/100)**. Ex.: custo 50,00 e margem 40 → venda 70,00.
- `dataDeCadastro` é preenchida com a data do dia; `status` padrão é `DISPONIVEL`.
- O ISBN é guardado sem hífens e não pode se repetir (409).
- Autor ou editora com livros cadastrados não pode ser removido (409).

## Como executar

Requer **Java 21 ou superior**. O Maven vem junto (`mvnw`).

**Com MySQL (XAMPP)** – o banco `api_livros` é criado sozinho na primeira execução (usuário `root` sem senha). Para já ter dados de exemplo, rode antes o `database/api_livros.sql` no phpMyAdmin.

```bash
./mvnw spring-boot:run            # Windows: mvnw.cmd spring-boot:run
```

**Sem MySQL (banco H2 em memória)**:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
```

Acesse http://localhost:8080/swagger-ui.html, clique em **Authorize** e entre com **admin / admin123**.

## Endpoints

| Método | Autor | Editora | Livro |
|---|---|---|---|
| POST | `/autores` | `/editoras` | `/livros` |
| GET por ID | `/autores/{id}` | `/editoras/{id}` | `/livros/{id}` |
| GET todos | `/autores` | `/editoras` | `/livros` |
| PUT | `/autores/{id}` | `/editoras/{id}` | `/livros/{id}` |
| DELETE | `/autores/{id}` | `/editoras/{id}` | `/livros/{id}` |

Exemplos prontos de todas as requisições estão em [`requisicoes.http`](requisicoes.http) (extensão REST Client do VS Code). As capturas de tela de cada requisição feita no Swagger, com uma breve explicação, estão em [`docs/Requisicoes-API.docx`](docs/Requisicoes-API.docx); os PNGs avulsos ficam em `docs/capturas/`.

## Testes

```bash
./mvnw test
```

O teste de integração roda o CRUD inteiro no H2 e confere os códigos 201/200/204/400/401/404/409 e o cálculo do preço de venda.
