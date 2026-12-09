# Microsserviço de Usuário (`usuario`)

API REST desenvolvida em **Java 17** e **Spring Boot** para cadastro e gestão de usuários, autenticação via **JWT**, gerenciamento de endereços e telefones vinculados e persistência em **PostgreSQL** (`db_usuario`).

> Parte do **Projeto Agendador de Tarefas** (arquitetura de microsserviços).

---

## 🛠️ Tecnologias

* **Linguagem & Build:** Java 17, Gradle
* **Framework & Persistência:** Spring Boot (WebMVC, Data JPA, Security), PostgreSQL, Lombok
* **Autenticação:** JWT (`jjwt` `0.13.0`)

---

## 🔌 Endpoints (`/usuario`)

* `POST /usuario` — Cadastra um novo usuário (`UsuarioDTO`)
* `POST /usuario/login` — Autentica credenciais (`email` e `senha`) e retorna token `Bearer <JWT>`
* `GET /usuario` — Busca dados de usuário por `email` (*query param*)
* `PUT /usuario` — Atualiza dados do usuário autenticado (header `Authorization` + `UsuarioDTO`)
* `DELETE /usuario/{email}` — Remove usuário por `email` (*path variable*)
* `POST /usuario/endereco` — Cadastra endereço vinculado ao usuário (`EnderecoDTO`)
* `PUT /usuario/endereco` — Atualiza endereço vinculado (`EnderecoDTO`)
* `POST /usuario/telefone` — Cadastra telefone vinculado ao usuário (`TelefoneDTO`)
* `PUT /usuario/telefone` — Atualiza telefone vinculado (`TelefoneDTO`)

---

## 🚀 Como Rodar Localmente

1. Crie o banco de dados `db_usuario` no PostgreSQL (`localhost:5432`).
2. Configure as credenciais de acesso em `src/main/resources/application.properties` (evitando subir senhas reais no repositório).
3. Execute a aplicação na raiz do projeto:

```powershell
.\gradlew.bat bootRun
