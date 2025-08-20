# API Fórum Challenge 🚀

## Oracle ONE + Alura

<p align="center">
  <strong>API REST para gerenciamento de tópicos em um fórum de discussão.</strong>
</p>

<p align="center">
  <a href="#-sobre-o-projeto">Sobre</a> •
  <a href="#-funcionalidades">Funcionalidades</a> •
  <a href="#-tecnologias">Tecnologias</a> •
  <a href="#-pré-requisitos">Pré-requisitos</a> •
  <a href="#-como-executar">Como Executar</a> •
  <a href="#-endpoints-da-api">Endpoints</a> •
</p>

<p align="center">
  <img alt="Status do Projeto" src="https://img.shields.io/badge/status-concluído-brightgreen?style=for-the-badge">
  <img alt="Java" src="https://img.shields.io/badge/Java-17-blue.svg?style=for-the-badge&logo=java">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring_Boot-3.x-green.svg?style=for-the-badge&logo=spring">
  <img alt="Licença" src="https://img.shields.io/badge/license-MIT-blue.svg?style=for-the-badge">
</p>

---

## 📌 Sobre o Projeto

Este projeto é uma API REST desenvolvida como parte do **Challenge Back-End da Oracle ONE + Alura**. O objetivo foi aplicar os conhecimentos adquiridos durante a formação, criando uma aplicação robusta para gerenciar os tópicos de um fórum de discussão.

A aplicação permite que usuários se autentiquem de forma segura e realizem um CRUD (Criar, Ler, Atualizar e Deletar) completo nos tópicos, seguindo as melhores práticas de desenvolvimento com o ecossistema Spring.

---

## ✨ Funcionalidades

-   🔐 **Autenticação:** Sistema de login com autenticação e autorização via `JWT (JSON Web Token)`.
-   📝 **Gerenciamento de Tópicos (CRUD):**
    -   **Criar:** Cadastro de novos tópicos.
    -   **Listar:** Visualização paginada de todos os tópicos ativos.
    -   **Detalhar:** Consulta de um tópico específico pelo seu ID.
    -   **Atualizar:** Edição de informações de um tópico (título, mensagem, status).
    -   **Excluir:** Exclusão lógica, marcando um tópico como inativo no banco de dados.

---

## 🛠️ Tecnologias

As seguintes ferramentas e tecnologias foram utilizadas na construção do projeto:

| Tecnologia | Descrição |
| :--- | :--- |
| **Java 17** | Linguagem de programação principal. |
| **Spring Boot 3** | Framework base para criação da aplicação. |
| **Spring MVC** | Utilizado para construir os endpoints da API REST. |
| **Spring Security**| Implementação da camada de segurança e autenticação com JWT. |
| **Spring Data JPA**| Camada de persistência de dados e comunicação com o banco. |
| **Hibernate** | Framework ORM para mapeamento objeto-relacional. |
| **Flyway** | Ferramenta para versionamento e migração de banco de dados. |
| **Lombok** | Biblioteca para reduzir código boilerplate (getters, setters, etc.). |
| **Maven** | Gerenciador de dependências e build do projeto. |
| **MySQL** | Banco de dados relacional utilizado no projeto. |

---

## 🎯 Pré-requisitos

Antes de começar, você vai precisar ter instalado em sua máquina as seguintes ferramentas:
* [JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
* [Maven](https://maven.apache.org/download.cgi)
* [MySQL](https://dev.mysql.com/downloads/installer/) (ou um container Docker com uma imagem do MySQL)
* Sua IDE de preferência (Ex: [IntelliJ](https://www.jetbrains.com/idea/download/), [VSCode](https://code.visualstudio.com/download) com extensões para Java/Spring)

---

## ⚙️ Como Executar

Siga os passos abaixo para rodar o projeto localmente:

1.  **Clone o repositório:**
    ```bash
    git clone SUA_URL_DO_REPOSITORIO.git
    cd nome-do-diretorio-do-projeto
    ```

2.  **Crie e configure o Banco de Dados:**
    -   Crie um banco de dados no MySQL chamado `forum_api` (ou o nome que preferir).
    -   Abra o arquivo `src/main/resources/application.properties`.
    -   Altere as propriedades `spring.datasource.url`, `spring.datasource.username` e `spring.datasource.password` com suas credenciais:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/forum_api
    spring.datasource.username=SEU_USUARIO_MYSQL
    spring.datasource.password=SUA_SENHA_MYSQL
    ```

3.  **Instale as dependências com Maven:**
    ```bash
    mvn clean install
    ```

4.  **Execute a aplicação:**
    ```bash
    mvn spring-boot:run
    ```

Pronto! A API estará disponível em `http://localhost:8080`.

---

## 🗺️ Endpoints da API

A API segue um fluxo de autenticação onde primeiro é necessário obter um token JWT para acessar os endpoints protegidos.

### Fluxo de Autenticação

```mermaid
graph TD
    A[Usuário envia POST /login com credenciais] --> B{Credenciais Válidas?};
    B -->|Sim| C[API retorna Token JWT];
    B -->|Não| D[Retorna Erro 401 - Não Autorizado];
    C --> E[Usuário usa o Token no Header 'Authorization: Bearer <token>' para acessar endpoints protegidos];
```
### Endpoints de Tópicos (Protegidos)

| Verbo  | Endpoint           | Descrição                     | Corpo da Requisição (Exemplo) |
| :----- | :----------------- | :---------------------------- | :--------------------------- |
| `POST` | `/login`           | Autentica um usuário e retorna um token JWT. | ``{ "login": "user@email.com", "senha": "123456" }`` |
| `POST` | `/topicos`         | Cria um novo tópico.          | ``{ "titulo": "Dúvida sobre Spring", "mensagem": "Como usar DTOs?", "curso": "Spring Boot" }`` |
| `GET`  | `/topicos`         | Lista todos os tópicos ativos (com paginação). | N/A |
| `GET`  | `/topicos/{id}`    | Detalha um tópico específico pelo ID. | N/A |
| `PUT`  | `/topicos/{id}`    | Atualiza as informações de um tópico. | ``{ "titulo": "Novo Título", "mensagem": "Nova mensagem" }`` |
| `DELETE`| `/topicos/{id}`  | Realiza a exclusão lógica de um tópico. | N/A |
