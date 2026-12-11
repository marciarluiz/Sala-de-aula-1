# Exercício de Modelagem UML — Sistema de Biblioteca

**Aluna:** João Victor Machado Gomes
**Curso:** Análise e Desenvolvimento de Sistemas  
**Disciplina:** Modelagem

---

## 1. Situação-problema

Uma instituição de ensino deseja informatizar sua biblioteca, pois atualmente os empréstimos são registrados manualmente, dificultando o controle dos livros disponíveis, dos usuários cadastrados e das datas de devolução.

O sistema deverá permitir que os usuários consultem livros, realizem empréstimos e devoluções. Já o bibliotecário poderá cadastrar livros, controlar exemplares e consultar empréstimos em atraso.

---

## 2. Etapa 1 — Identificação dos requisitos

**1. Qual é o principal problema que o sistema pretende resolver?**

O controle manual dos empréstimos da biblioteca, que dificulta o acompanhamento dos livros disponíveis, dos usuários cadastrados e dos prazos de devolução.

**2. Quem serão os atores que interagirão com o sistema?**

- Usuário
- Bibliotecário

**3. Requisitos funcionais**

| Código | Requisito |
|---|---|
| RF01 | O sistema deve permitir consultar livros disponíveis. |
| RF02 | O sistema deve permitir realizar empréstimos de exemplares. |
| RF03 | O sistema deve permitir registrar a devolução de exemplares. |
| RF04 | O sistema deve permitir ao bibliotecário cadastrar livros. |
| RF05 | O sistema deve permitir ao bibliotecário controlar exemplares. |
| RF06 | O sistema deve permitir ao bibliotecário consultar empréstimos em atraso. |

**4. Requisitos não funcionais**

| Código | Requisito |
|---|---|
| RNF01 | Segurança: o sistema deve possuir login e senha para proteger as informações e restringir determinadas funções ao bibliotecário. |
| RNF02 | Desempenho: o sistema deve apresentar os resultados das consultas de livros em poucos segundos. |

**5. Regras de negócio do empréstimo**

- Somente exemplares disponíveis podem ser emprestados.
- O usuário precisa estar cadastrado no sistema.
- O usuário não pode realizar empréstimos se possuir pendências ou empréstimos em atraso.
- Cada usuário deve respeitar o limite de empréstimos permitido pela biblioteca.
- Todo empréstimo deve possuir uma data de devolução.
- Quando um exemplar é emprestado, ele fica indisponível.
- Após a devolução, o exemplar volta a ficar disponível.

---

## 3. Etapa 2 — Diagrama de casos de uso

O diagrama apresenta os atores e as principais funcionalidades do sistema de biblioteca.

```mermaid
flowchart LR
    U(["Usuário"])
    B(["Bibliotecário"])

    subgraph SISTEMA["Sistema de Biblioteca"]
        UC1([Consultar livros])
        UC2([Realizar empréstimo])
        UC3([Devolver exemplar])
        UC4([Cadastrar livro])
        UC5([Consultar empréstimos em atraso])
    end

    U --- UC1
    U --- UC2
    U --- UC3

    B --- UC4
    B --- UC5
```

---

## 4. Etapa 3 — Diagrama de classes

O diagrama de classes apresenta as principais classes do sistema, seus atributos, métodos e relacionamentos.

```mermaid
classDiagram
    class Livro {
        -String titulo
        -String autor
        -String isbn
        +cadastrar() void
        +consultarDados() void
        +atualizarCadastro() void
    }

    class Exemplar {
        -int codigo
        -boolean disponivel
        +emprestar() void
        +devolver() void
        +verificarDisponibilidade() boolean
    }

    class Usuario {
        -String nome
        -String matricula
        +consultarLivros() void
        +realizarEmprestimo() void
        +devolverExemplar() void
    }

    class Emprestimo {
        -Date dataEmprestimo
        -Date dataDevolucao
        +registrar() void
        +registrarDevolucao() void
        +verificarAtraso() boolean
    }

    Livro "1" -- "1..*" Exemplar : possui
    Usuario "1" -- "0..*" Emprestimo : realiza
    Exemplar "1" -- "0..*" Emprestimo : participa
```

**Questões**

**1. Quais métodos cada classe deverá possuir?**

- Livro: cadastrar(), consultarDados() e atualizarCadastro().
- Exemplar: emprestar(), devolver() e verificarDisponibilidade().
- Usuário: consultarLivros(), realizarEmprestimo() e devolverExemplar().
- Empréstimo: registrar(), registrarDevolucao() e verificarAtraso().

**2. Qual é o relacionamento entre Livro e Exemplar?**

É um relacionamento de 1 para muitos (1..*), pois um livro pode possuir vários exemplares, mas cada exemplar pertence a um único livro.

**3. Qual é o relacionamento entre Usuário e Empréstimo?**

É um relacionamento de 1 para muitos (1 para 0..*), pois um usuário pode realizar vários empréstimos, e cada empréstimo pertence a um único usuário.

**4. Um usuário pode ter vários empréstimos?**

Sim. Um usuário pode realizar vários empréstimos, respeitando o limite estabelecido pelas regras da biblioteca.

**5. Como representar as multiplicidades entre as classes?**

As multiplicidades são representadas pelos números nas extremidades das linhas do diagrama:

- 1: representa exatamente um.
- 0..*: representa zero ou muitos.
- 1..*: representa um ou muitos.

---

## 5. Etapa 4 — Diagrama de sequência (empréstimo de um exemplar)

O diagrama de sequência demonstra a comunicação entre o usuário, o sistema e o exemplar durante a realização de um empréstimo.

```mermaid
sequenceDiagram
    autonumber
    actor U as Usuário
    participant S as Sistema
    participant E as Exemplar
    participant EM as Empréstimo

    U->>S: Solicitar empréstimo
    S->>E: Verificar disponibilidade
    E-->>S: Informar disponibilidade

    alt Exemplar disponível
        S->>S: Verificar autorização do usuário

        alt Usuário autorizado
            S->>EM: Registrar empréstimo
            EM-->>S: Confirmar registro
            S->>E: Marcar como indisponível
            S-->>U: Confirmar empréstimo
        else Usuário não autorizado
            S-->>U: Informar que o empréstimo não foi autorizado
        end

    else Exemplar indisponível
        S-->>U: Informar que o exemplar não está disponível
    end
```

**Descrição do processo:**

1. O usuário solicita o empréstimo de um exemplar.
2. O sistema verifica se o exemplar está disponível.
3. Se estiver disponível, o sistema verifica se o usuário está autorizado a realizar o empréstimo.
4. Se o usuário estiver autorizado, o sistema registra o empréstimo.
5. O exemplar passa a ficar indisponível.
6. O sistema confirma a operação ao usuário.
7. Caso o exemplar não esteja disponível ou o usuário não esteja autorizado, o sistema informa que o empréstimo não pode ser realizado.
