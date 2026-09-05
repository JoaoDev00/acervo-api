# 📚 Acervo API

API REST para gerenciamento de um acervo de livros, desenvolvida com Java e Spring Boot.

Esse projeto foi criado com o objetivo de praticar desenvolvimento backend, criação de APIs, persistência de dados e implementação de regras de negócio.

Atualmente o sistema permite cadastrar usuários e livros, realizar empréstimos e registrar devoluções.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- H2
- Maven
- Lombok

## Funcionalidades

- Cadastro e consulta de usuários
- Cadastro e consulta de livros
- Atualização e exclusão de registros
- Empréstimo de livros
- Devolução de livros
- Controle de disponibilidade dos livros
- Senhas protegidas utilizando BCrypt

## Estrutura do projeto

O projeto está dividido principalmente em:

- `controller` - endpoints da API
- `service` - regras de negócio
- `repository` - acesso aos dados
- `model` - entidades da aplicação

## Empréstimos

Ao realizar um empréstimo, o sistema verifica se o livro e o usuário existem e se o livro está disponível.

Quando o empréstimo é realizado, o status do livro é alterado para `EMPRESTADO`.

Na devolução, o livro volta para o status `DISPONIVEL`.

As operações de empréstimo e devolução utilizam transações para evitar inconsistências nos dados em caso de falha durante o processo.

## Segurança

As senhas dos usuários são processadas com BCrypt antes de serem armazenadas.

O campo de senha também não é retornado nas respostas JSON da API.

A autenticação e autorização ainda estão em desenvolvimento.

## Como executar

### Requisitos

- Java 21
- Maven

Clone o repositório:

```bash
git clone https://github.com/JoaoDev00/acervo-api.git