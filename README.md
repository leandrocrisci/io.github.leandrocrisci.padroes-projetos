# Cadastro de escolas com busca de CEP

Exercicio simples de Spring Boot baseado no laboratorio de padroes de projeto. O cadastro de uma escola recebe um CEP, consulta o ViaCEP e preenche o endereco. Enderecos ja consultados sao reaproveitados.

## Executar

Use Java 25 e o Maven Wrapper do projeto:

```powershell
.\mvnw.cmd spring-boot:run
```

O banco H2 e em memoria: os dados sao apagados quando a aplicacao e encerrada.

Veja [PADROES-PROJETOS.md](./PADROES-PROJETOS.md) para entender como o exercicio funciona e quais padroes ele demonstra.

## Testar pela web com Swagger UI

Com a aplicacao em execucao, abra [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html). A interface permite testar os endpoints sem instalar Postman.

Para cadastrar uma escola, expanda `POST /api/escolas`, clique em **Try it out**, informe o JSON abaixo e clique em **Execute**:

```json
{
  "nome": "Escola Exemplo",
  "tipo": "publica",
  "telefone": "1133334444",
  "email": "contato@escola.com.br",
  "endereco": {
    "cep": "01001-000"
  }
}
```

O documento OpenAPI tambem fica disponivel em `http://localhost:8080/v3/api-docs`.

## API

Cadastre uma escola em `POST /api/escolas`:

```json
{
  "nome": "Escola Exemplo",
  "tipo": "publica",
  "telefone": "1133334444",
  "email": "contato@escola.com.br",
  "endereco": {
    "cep": "01001-000"
  }
}
```

O retorno inclui os dados do endereco consultados no ViaCEP. Para listar as escolas, use `GET /api/escolas`; para consultar uma escola, use `GET /api/escolas/{id}`.

## Padroes demonstrados

- **Singleton:** o Spring cria e reutiliza os objetos anotados com `@Service` e `@RestController`.
- **Repository:** `EscolaRepository` e `EnderecoEscolaRepository` acessam os dados com Spring Data JPA.
- **Facade (ideia aplicada):** `EscolaController` oferece uma API simples e encaminha o fluxo para o servico.
