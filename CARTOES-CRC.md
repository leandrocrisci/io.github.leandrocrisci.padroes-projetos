# Cartões CRC do cadastro de escolas

## O que é um cartão CRC?

CRC significa **Classe, Responsabilidade e Colaboradores**. Cada cartão resume o que uma classe faz e com quais outras classes trabalha. É uma forma simples de planejar a divisão do sistema antes ou durante a implementação.

## Cartões do projeto

### EscolaController

**Classe:** `EscolaController`

**Responsabilidades:**
- Receber as requisições HTTP para listar, consultar e cadastrar escolas.
- Encaminhar as operações para o serviço e devolver a resposta HTTP.

**Colaboradores:** `EscolaService`, `Escola`

### EscolaService

**Classe:** `EscolaService`

**Responsabilidades:**
- Listar escolas e buscar uma escola pelo identificador.
- Validar e normalizar o CEP informado no cadastro.
- Reutilizar um endereço salvo ou consultar o ViaCEP.
- Salvar o endereço e associá-lo à escola antes de salvar a escola.

**Colaboradores:** `EscolaRepository`, `EnderecoEscolaRepository`, `ViaCepService`, `Escola`, `EnderecoEscola`, `EnderecoViaCep`

### EscolaRepository

**Classe:** `EscolaRepository`

**Responsabilidades:**
- Salvar, listar e buscar escolas no banco de dados.

**Colaboradores:** `Escola`

### EnderecoEscolaRepository

**Classe:** `EnderecoEscolaRepository`

**Responsabilidades:**
- Buscar endereços pelo CEP.
- Salvar endereços no banco de dados.

**Colaboradores:** `EnderecoEscola`

### ViaCepService

**Classe:** `ViaCepService`

**Responsabilidades:**
- Consultar o serviço ViaCEP usando o CEP.
- Converter a resposta HTTP para `EnderecoViaCep`.

**Colaboradores:** ViaCEP, `EnderecoViaCep`

### Escola

**Classe:** `Escola`

**Responsabilidades:**
- Representar uma escola com identificador, nome, tipo, telefone e e-mail.
- Manter a associação com seu endereço.

**Colaboradores:** `EnderecoEscola`

### EnderecoEscola

**Classe:** `EnderecoEscola`

**Responsabilidades:**
- Representar e armazenar o endereço associado às escolas.
- Usar o CEP como identificador do endereço.

**Colaboradores:** `Escola`

### EnderecoViaCep

**Classe:** `EnderecoViaCep`

**Responsabilidades:**
- Receber os dados retornados pela API ViaCEP.
- Informar quando o serviço não encontrou o CEP.

**Colaboradores:** `ViaCepService`, `EscolaService`

## Fluxo resumido do cadastro

`EscolaController` → `EscolaService` → `EnderecoEscolaRepository`

Se o endereço ainda não estiver salvo:

`EscolaService` → `ViaCepService` → ViaCEP

Depois, o serviço salva o endereço e a escola nos respectivos repositórios.
