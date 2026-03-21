# 🎓 Sistema Acadêmico API (Core)

Esta API RESTful foi desenvolvida como o motor de um sistema de gestão acadêmica. O projeto evoluiu de uma arquitetura baseada em armazenamento em memória (Collections) para um ecossistema robusto utilizando persistência relacional, boas práticas de segurança de dados e validações rigorosas.

---

## 🛠️ Tecnologias e Ferramentas

* **Java 21+** (Utilização de `records` e `Streams`)
* **Spring Boot 3.x**
* **Spring Data JPA** (Mapeamento Objeto-Relacional - ORM)
* **H2 Database** (Banco de dados relacional em memória para desenvolvimento/testes)
* **Jakarta Bean Validation** (Validação de integridade de dados)
* **Maven** (Gerenciamento de dependências)

---

## 🏛️ Arquitetura e Padrões de Projeto

A aplicação segue uma arquitetura em camadas bem definida, garantindo a separação de responsabilidades (Separation of Concerns):

* **Controllers:** Gerenciam o roteamento HTTP, os Status Codes e expõem os endpoints REST.
* **Services:** Isolam toda a regra de negócio e orquestram a comunicação entre o banco de dados e os controladores.
* **Repositories:** Interfaces do Spring Data JPA que abstraem a complexidade das consultas SQL.
* **DTO Pattern (Data Transfer Object):** Utilização de `records` do Java para criar Dublês de Entrada (`RequestDTO`) e Dublês de Saída (`ResponseDTO`). Isso previne o *Overposting* e garante que a Entidade de banco de dados (`@Entity`) nunca seja exposta diretamente na web.

---

## 🚀 Funcionalidades e Aprendizados Consolidados

* **Relacionamentos de Banco de Dados (1:N):** Implementação de chaves estrangeiras (`@ManyToOne`) conectando Alunos às suas respectivas Turmas.
* **Injeção de Dependência:** Gerenciamento de ciclo de vida dos Beans com o Spring IoC Container.
* **Validação de Entrada:** Blindagem da API com anotações como `@Valid`, `@NotBlank` e `@NotNull`, retornando `400 Bad Request` automático para dados inconsistentes.
* **Tratamento de Exceções:** Uso de blocos `try/catch` e manipulação de `Optional` no nível do Service para devolver `404 Not Found` de forma elegante quando recursos não existem.

---

## 📋 Roadmap do Projeto

- [x] Configuração inicial e estrutura de pacotes (MVC).
- [x] CRUD de Alunos com persistência inicial em `List`.
- [x] Refatoração para Banco de Dados Relacional (H2 + JPA).
- [x] Implementação do Padrão DTO com Java Records.
- [x] Validação de Dados (Bean Validation).
- [x] Relacionamento 1:N (Turma e Alunos).

---

## ⚙️ Como executar localmente

1. Certifique-se de ter o **JDK 21+** e o **Maven** instalados.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/gsnog/sistema-academico.git](https://github.com/gsnog/sistema-academico.git)
