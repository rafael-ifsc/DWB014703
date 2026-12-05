# Distribuição e implantação

## 1. Gerar o pacote (.jar)

```bash
./mvnw clean package          # Windows: mvnw.cmd clean package
```

O arquivo `target/api-livros-1.0.0.jar` já contém o servidor Tomcat embutido e todas as dependências. Basta ter Java 21+ na máquina de destino.

## 2. Configuração por variáveis de ambiente

Nenhuma senha precisa ficar no código: o `application.properties` lê estas variáveis (entre parênteses, o valor usado se a variável não existir).

| Variável | Para que serve | Padrão |
|---|---|---|
| `DB_URL` | URL JDBC do MySQL | `jdbc:mysql://localhost:3306/api_livros?createDatabaseIfNotExist=true...` |
| `DB_USUARIO` | usuário do banco | `root` |
| `DB_SENHA` | senha do banco | vazio |
| `API_USUARIO` | usuário do HTTP Basic | `admin` |
| `API_SENHA` | senha do HTTP Basic | `admin123` |
| `PORT` | porta HTTP | `8080` |

## 3. Executar no servidor

```bash
# Linux
export DB_URL="jdbc:mysql://servidor-mysql:3306/api_livros"
export DB_USUARIO=api
export DB_SENHA=troque-esta-senha
export API_SENHA=outra-senha-forte
java -jar api-livros-1.0.0.jar
```

```powershell
# Windows (PowerShell)
$env:DB_SENHA = "troque-esta-senha"
$env:API_SENHA = "outra-senha-forte"
java -jar api-livros-1.0.0.jar
```

Antes da primeira execução em produção, crie o banco com `database/api_livros.sql` e um usuário próprio para a API (não use o `root`).

## 4. Com Docker

O `Dockerfile` compila o projeto e gera uma imagem só com o Java de execução:

```bash
docker build -t api-livros .
docker run -p 8080:8080 \
  -e DB_URL="jdbc:mysql://host.docker.internal:3306/api_livros?createDatabaseIfNotExist=true" \
  -e DB_USUARIO=root -e DB_SENHA= \
  api-livros
```

## 5. Em nuvem (Render, Railway e similares)

1. Suba o projeto para o GitHub.
2. Crie um serviço web apontando para o repositório, usando o `Dockerfile`.
3. Crie um banco MySQL no próprio serviço e copie os dados de conexão para `DB_URL`, `DB_USUARIO` e `DB_SENHA`.
4. Defina `API_SENHA`. A plataforma informa a porta em `PORT`, que a API já lê.

Depois do deploy, a documentação fica em `https://<seu-endereco>/swagger-ui.html`.
