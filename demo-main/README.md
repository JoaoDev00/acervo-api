# 📚 Sistema de Gestão de Acervo e Empréstimos - Backend

Este é o "coração" de um sistema de biblioteca robusto, desenvolvido com o objetivo de gerenciar o ciclo de vida completo de livros, usuários e o fluxo de empréstimos/devoluções. O projeto foi construído seguindo as melhores práticas de desenvolvimento, com separação de responsabilidades e tratamento global de exceções.

![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![React](https://img.shields.io/badge/react-%2320232a.svg?style=for-the-badge&logo=react&logoColor=%2361DAFB)

---

## 🚀 Principais Funcionalidades

* **CRUD Completo de Livros:** Gestão de títulos, autores e status do acervo.
* **Gestão de Usuários:** Cadastro e organização de pessoas vinculadas ao sistema.
* **Lógica de Negócio de Empréstimos:** Controle inteligente que impede o empréstimo de livros já ocupados.
* **Fluxo de Devolução:** Atualização automática de status e datas ao retornar um exemplar.
* **Escudo de Erros (Global Exception Handler):** Tratamento centralizado de erros para fornecer respostas JSON limpas ao Frontend.
* **Persistência de Dados:** Configuração de banco de dados H2 com salvamento em arquivo físico (`/data`).

---

## 📐 Arquitetura do Sistema

O projeto utiliza uma arquitetura em camadas (Controller, Service, Repository) para garantir que a lógica de negócio esteja isolada da infraestrutura.

```mermaid
graph TD
    A[Frontend React] -->|JSON/HTTP| B[Controller]
    B --> C[Service - Regras de Negócio]
    C --> D[Repository - JPA]
    D --> E[Base de Dados H2]
    C -->|Validação| F[Global Exception Handler]
