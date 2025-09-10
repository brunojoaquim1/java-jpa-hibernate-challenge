# 🎟️ Event Control

Sistema de **gerenciamento de eventos** desenvolvido como parte do **Desafio: Modelo de Domínio e ORM** do curso de Java Spring Professional (Prof. Nélio Alves).

## 📌 Proposta do Exercício
O desafio consistia em:
- Modelar o **domínio de um sistema de eventos**, a partir de um diagrama de classes fornecido.
- Implementar as entidades no **JPA/Hibernate** com os relacionamentos corretos:
  - **Atividade ↔ Participante** → Muitos-para-Muitos  
  - **Atividade ↔ Categoria** → Muitos-para-Um  
  - **Atividade ↔ Bloco** → Um-para-Muitos
- Criar a estrutura de mapeamento ORM respeitando as chaves estrangeiras, tabelas de junção e cardinalidades.

## 🛠️ Tecnologias Utilizadas
- **Java 17+**
- **Spring Boot 3**
- **JPA / Hibernate**
- **H2 Database** (ambiente de testes)
- **Maven**

## 📂 Estrutura do Domínio
- **Categoria**: representa o tipo da atividade (ex: curso, oficina).  
- **Atividade**: evento em si (possui descrição, preço, categoria e blocos de horários).  
- **Bloco**: um intervalo de tempo associado a uma atividade.  
- **Participante**: usuário inscrito nas atividades.  

## 🚀 Funcionalidades Implementadas
- CRUD das entidades de domínio.  
- Mapeamento ORM fiel ao diagrama fornecido.  
- Testes com banco em memória (H2).  

## 🎯 Objetivo de Aprendizado
Praticar:
- Modelagem de domínio real.  
- Implementação de **relacionamentos complexos no JPA**.  
- Integração com banco relacional e geração automática de schema pelo Hibernate.  

---

📖 Projeto criado para fins educacionais, acompanhando o curso do Prof. **Nélio Alves**.
