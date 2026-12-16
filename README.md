# Sistema de Gestão de Biblioteca (`SistemaBiblioteca_PB`)

Implementação em **Java** do sistema de gestão de biblioteca para o **TP2 — Projeto de Bloco** (Engenharia de Software), partindo da modelagem UML em `docs/` para o código-fonte orientado a objetos em `src/` e um menu interativo no terminal.

## O Que Foi Utilizado no Projeto

* **Linguagem:** **Java** (programação orientada a objetos, classes abstratas, herança, polimorfismo, composição e encapsulamento).
* **APIs e Recursos da Linguagem:**
  * `java.time.LocalDate` e `java.time.temporal.ChronoUnit` para controle de datas de empréstimo, devolução e cálculo de dias de atraso.
  * `java.util.List` e `java.util.ArrayList` para gerenciar exemplares, membros, empréstimos e reservas.
  * `java.util.Scanner` para leitura interativa de opções e entradas no console.
  * Exceções (`IllegalArgumentException`, `IllegalStateException` e `NumberFormatException`) com blocos `try/catch` para validação de regras de negócio e entradas inválidas.
* **Modelagem e Documentação:** Diagramas UML (Classes, Sequência e Comunicação) exportados em PDF na pasta `docs/`.
* **Ambiente, Versionamento e Apresentação:** Compilação e execução direta via terminal (`javac *.java` e `java Main`), controle de versão com **Git / GitHub** e gravação da defesa em vídeo no **Loom**.

## Estrutura do Repositório

```text
SistemaBiblioteca_PB/
├── docs/          # Diagramas UML exportados (Classes, Sequência e Comunicação)
├── src/           # Classes Java (sem declaração de package para facilitar o javac *.java)
│   ├── Main.java
│   ├── Bibliotecario.java
│   ├── Membro.java
│   ├── Aluno.java
│   ├── Professor.java
│   ├── Funcionario.java
│   ├── Livro.java
│   ├── Exemplar.java
│   ├── Emprestimo.java
│   ├── Reserva.java
│   └── Multa.java
└── README.md