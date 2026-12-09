# Microsserviço de Usuário (`usuario`)

API REST em Java 17 e Spring Boot para cadastro e gestão de usuários, autenticação JWT e gerenciamento de endereços e telefones com PostgreSQL.

## Tecnologias

* Java 17 e Gradle
* Spring Boot (WebMVC, Data JPA, Security)
* JWT (`jjwt` 0.13.0)
* PostgreSQL e Lombok

## Endpoints (`/usuario`)

* `POST /usuario` — Cadastra usuário (`UsuarioDTO`)
* `POST /usuario/login` — Autentica e retorna token `Bearer <JWT>` (`email` e `senha`)
* `GET /usuario` — Busca usuário por `email` (query param)
* `PUT /usuario` — Atualiza usuário autenticado (header `Authorization` + `UsuarioDTO`)
* `DELETE /usuario/{email}` — Remove usuário por `email` (path variable)
* `POST /usuario/endereco` — Cadastra endereço (`EnderecoDTO`)
* `PUT /usuario/endereco` — Atualiza endereço por `id` (`EnderecoDTO`)
* `POST /usuario/telefone` — Cadastra telefone (`TelefoneDTO`)
* `PUT /usuario/telefone` — Atualiza telefone por `telefone` (`TelefoneDTO`)

## Como rodar

1. Crie o banco `db_usuario` no PostgreSQL (`localhost:5432`).
2. Verifique as credenciais em `src/main/resources/application.properties`.
3. Execute a aplicação:

```powershell
.\gradlew.bat bootRun
