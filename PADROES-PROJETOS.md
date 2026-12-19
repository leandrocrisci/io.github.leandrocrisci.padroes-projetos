# Padrões de projeto no cadastro de escolas

Este projeto é um exercício de Spring Boot para cadastrar escolas e preencher o endereço consultando o ViaCEP.

Veja também os [cartões CRC](./CARTOES-CRC.md) das classes principais.

## Como funciona

Ao enviar uma escola com um CEP:

1. `EscolaController` recebe o pedido HTTP.
2. `EscolaService` valida e normaliza o CEP.
3. `EnderecoEscolaRepository` verifica se o endereço já está salvo.
4. Se ainda não estiver, `ViaCepService` consulta o ViaCEP e o endereço é salvo.
5. A escola é salva com o endereço encontrado.

Assim, escolas que usam o mesmo CEP podem reaproveitar o mesmo endereço.

## Organização do código

- `controller`: recebe as chamadas da API e devolve as respostas.
- `service`: contém o fluxo de cadastro e a integração com o ViaCEP.
- `repository`: consulta e salva os dados usando Spring Data JPA.
- `model`: representa a escola, o endereço e a resposta recebida do ViaCEP.

## Padrões demonstrados

- **Singleton do Spring:** componentes como `EscolaService` e `EscolaController` são, por padrão, criados uma vez pelo Spring e reutilizados.
- **Repository:** `EscolaRepository` e `EnderecoEscolaRepository` usam `JpaRepository` para acessar os dados sem escrever SQL para as operações básicas.
- **Facade (ideia aplicada):** a API de `EscolaController` oferece um ponto simples para cadastrar e consultar escolas, enquanto o serviço cuida dos detalhes.

O exemplo não implementa Strategy como um padrão separado. O Spring Data JPA utiliza interfaces de repositório, mas isso, por si só, não significa que este projeto implementa o padrão Strategy.

## Testar pela web

Inicie a aplicação:

```powershell
.\mvnw.cmd spring-boot:run
```

Abra o [Swagger UI](http://localhost:8080/swagger-ui/index.html). Para cadastrar uma escola, selecione `POST /api/escolas`, clique em **Try it out**, envie o JSON e clique em **Execute**:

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

O CEP pode ser informado com ou sem hífen. A aplicação consulta o serviço externo ViaCEP; para isso, precisa de acesso à internet.

Outras chamadas disponíveis:

- `GET /api/escolas`: lista as escolas.
- `GET /api/escolas/{id}`: consulta uma escola pelo identificador.

## Testes automatizados

Execute os testes JUnit com:

```powershell
.\mvnw.cmd test
```

`EscolaServiceTest` verifica a consulta e o preenchimento do endereço, o reaproveitamento de um endereço salvo e a rejeição de um CEP inválido. Os testes usam mocks, então não precisam acessar o ViaCEP.

## Tecnologias

Java 25, Spring Boot, Spring Data JPA, OpenFeign, OpenAPI/Swagger UI e H2. O H2 está configurado em memória: os dados são apagados quando a aplicação é encerrada.
