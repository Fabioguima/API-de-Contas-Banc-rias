# API de Contas Bancarias

Projeto desenvolvido em Java com Spring Boot para gerenciar contas bancarias usando API REST, Spring Data JPA e banco de dados H2 em memoria.

## Objetivo

Criar uma API REST simples capaz de cadastrar, consultar e gerenciar contas bancarias. O projeto aplica conceitos de Orientacao a Objetos, como encapsulamento, atributos privados, construtores, getters, setters e metodos de negocio.

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Estrutura do projeto

```text
src/main/java/com/example/demo
|-- DemoApplication.java
|-- config/DadosIniciaisConfig.java
|-- controller/ContaBancariaController.java
|-- model/ContaBancaria.java
|-- repository/ContaBancariaRepository.java
|-- service/ContaBancariaService.java
```

## Como executar

Abra o PowerShell dentro da pasta do projeto:

```powershell
cd "Caminho Onde Seu projeto ficou salvo"
```

Depois execute:

```powershell
.\run.bat
```

Se a aplicacao iniciar corretamente, o terminal deve mostrar uma mensagem parecida com:

```text
Tomcat started on port 8080
Started DemoApplication
```

## Acessos

API:

```text
http://localhost:8080/contas
```

Console H2:

```text
http://localhost:8080/h2
```

Dados para entrar no H2:

```text
JDBC URL: jdbc:h2:mem:meubanco
User Name: sa
Password: deixe em branco
```

## Endpoints da API

### Criar conta

```http
POST http://localhost:8080/contas
Content-Type: application/json

{
  "numeroConta": "0004",
  "nomeTitular": "Maria Souza",
  "ativa": true
}
```

### Listar todas as contas

```http
GET http://localhost:8080/contas
```

### Buscar conta por ID

```http
GET http://localhost:8080/contas/1
```

### Depositar valor

```http
PUT http://localhost:8080/contas/1/depositar
Content-Type: application/json

{
  "valor": 100.0
}
```

### Sacar valor

```http
PUT http://localhost:8080/contas/1/sacar
Content-Type: application/json

{
  "valor": 50.0
}
```

### Ativar ou desativar conta

```http
PUT http://localhost:8080/contas/1/status?ativa=false
```

## Dados iniciais

Ao iniciar a aplicacao, a classe `DadosIniciaisConfig` cadastra automaticamente tres contas para teste:

```text
0001 - Ana Silva - saldo 500.0 - ativa
0002 - Joao Santos - saldo 250.0 - ativa
0003 - Carlos Lima - saldo 0.0 - inativa
```

## Observacao sobre a porta 8080

Se aparecer a mensagem `Port 8080 was already in use`, significa que a aplicacao ja esta rodando ou outro programa esta usando essa porta.

Para testar, acesse:

```text
http://localhost:8080/contas
```

Se quiser parar o processo na porta 8080, use:

```powershell
Stop-Process -Id (Get-NetTCPConnection -LocalPort 8080).OwningProcess -Force
```

Depois execute novamente:

```powershell
.\run.bat
```
