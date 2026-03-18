# 🎓 Sistema Acadêmico API (Core)

Esta API está sendo desenvolvida como base para um sistema de gestão acadêmica. O foco atual é a construção de uma **arquitetura sólida** e o domínio do protocolo **HTTP** com **Spring Boot**, utilizando persistência em memória para validar a lógica de negócio antes da implementação de camadas de persistência mais robustas.

---

## 🛠️ Arquitetura e Escolhas Técnicas

Optei por uma abordagem incremental para garantir o entendimento profundo de cada camada do ecossistema Spring:

* **Controllers:** Responsáveis por expor os endpoints e gerenciar as requisições/respostas.
* **Services:** Camada onde reside a inteligência do sistema e as regras de negócio.
* **In-Memory Storage:** Utilização de Java Collections (`ArrayList`, `Map`) para simular o armazenamento de dados, permitindo focar na lógica antes de introduzir bancos de dados.
* **DTOs (Data Transfer Objects):** Implementados para transitar dados de forma segura e organizada entre as camadas.

## 🚀 O que estou praticando neste estágio:

* **Injeção de Dependência:** Uso de `@Service`, `@RestController` e `@Autowired`.
* **Verbos HTTP:** Implementação de operações seguindo os padrões REST (GET, POST, PUT, DELETE).
* **Java Streams:** Manipulação eficiente de listas e filtros.
* **Status Codes:** Retorno apropriado de respostas (ex: `201 Created`, `404 Not Found`).

## 📋 Roadmap de Aprendizado

- [x] Configuração inicial e estrutura de pacotes.
- [ ] CRUD de Alunos com persistência em `List`.
- [ ] Tratamento de exceções customizadas (ex: AlunoNãoEncontrado).
- [ ] Implementação de **Spring Data JPA** e **H2 Database**.
- [ ] Validações de entrada com **Bean Validation**.

## ⚙️ Como executar

1. Certifique-se de ter o **JDK 21+** instalado.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/seu-usuario/seu-repositorio.git](https://github.com/seu-usuario/seu-repositorio.git)
