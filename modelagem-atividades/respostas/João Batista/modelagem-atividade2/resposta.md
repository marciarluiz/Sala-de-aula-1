# Atividade 2 — Modelagem de Sistemas: Sistema de Biblioteca

**Disciplina:** Modelagem de Sistemas  
**Aluno:** João Batista Almeida  
**Curso:** Análise e Desenvolvimento de Sistemas (ADS/UEPB)  
**Data:** 17 de dezembro de 2026

---

## Etapa 1 — Identificação dos requisitos

### 1. Qual é o principal problema que o sistema pretende resolver?

O controle da biblioteca é feito manualmente, o que dificulta saber quais
livros estão disponíveis, quem pegou cada exemplar e quais devoluções estão
atrasadas. O sistema informatiza esse controle: cadastra livros, exemplares
e usuários, registra empréstimos e devoluções e permite identificar atrasos.

### 2. Quem serão os atores que interagirão com o sistema?

- **Usuário:** consulta livros, solicita empréstimos e realiza devoluções.
- **Bibliotecário:** cadastra livros e exemplares, mantém o cadastro de
  usuários e consulta os empréstimos em atraso.

### 3. Requisitos funcionais (pelo menos cinco)

- **RF01:** O sistema deve permitir que o usuário consulte os livros
  cadastrados e a disponibilidade dos exemplares.
- **RF02:** O sistema deve permitir realizar o empréstimo de um exemplar
  disponível para um usuário autorizado.
- **RF03:** O sistema deve permitir registrar a devolução de um exemplar,
  tornando-o disponível novamente.
- **RF04:** O sistema deve permitir que o bibliotecário cadastre livros e
  controle os seus exemplares.
- **RF05:** O sistema deve permitir que o bibliotecário consulte os
  empréstimos em atraso.
- **RF06:** O sistema deve manter o cadastro de usuários, incluindo a
  informação de se o usuário está autorizado a emprestar.

### 4. Requisitos não funcionais (dois)

- **RNF01 (Usabilidade):** A interface deve ser simples e clara, para que o
  usuário consiga consultar e emprestar sem treinamento.
- **RNF02 (Segurança):** Somente o bibliotecário autenticado pode cadastrar
  livros e consultar atrasos, e os dados dos usuários devem ser protegidos.

### 5. Regras de negócio do empréstimo

- Só pode ser emprestado um exemplar que esteja **disponível**; um exemplar
  já emprestado não pode ser emprestado de novo antes da devolução.
- O usuário precisa estar **cadastrado e autorizado** a emprestar.
- Todo empréstimo registra a **data do empréstimo** e a **data prevista de
  devolução**, calculada a partir de um prazo padrão.
- Na devolução, o exemplar volta a ficar **disponível**.
- Um empréstimo está **em atraso** quando a data atual ultrapassa a data
  prevista de devolução e o exemplar ainda não foi devolvido.

---

## Etapa 2 — Diagrama de casos de uso

Arquivo: `diagrama-casos-de-uso.puml`

```plantuml
@startuml diagrama-casos-de-uso
title Diagrama de Casos de Uso - Sistema de Biblioteca

left to right direction
skinparam actorStyle awesome

actor "Usuário" as Usuario
actor "Bibliotecário" as Bibliotecario

rectangle "Sistema de Biblioteca" {
  usecase "Consultar livros" as UC1
  usecase "Realizar empréstimo" as UC2
  usecase "Devolver exemplar" as UC3
  usecase "Cadastrar livro e exemplares" as UC4
  usecase "Consultar empréstimos em atraso" as UC5
  usecase "Manter cadastro de usuários" as UC6
}

Usuario --> UC1
Usuario --> UC2
Usuario --> UC3

Bibliotecario --> UC4
Bibliotecario --> UC5
Bibliotecario --> UC6

@enduml
```

**Explicação:** o retângulo é a fronteira do sistema; dentro dele ficam os
casos de uso (as funcionalidades), e fora ficam os atores. O Usuário se liga
a *Consultar livros*, *Realizar empréstimo* e *Devolver exemplar*. O
Bibliotecário se liga a *Cadastrar livro e exemplares*, *Consultar
empréstimos em atraso* e *Manter cadastro de usuários*. Cada caso de uso
corresponde a um requisito funcional da Etapa 1 (RF01–RF06).

---

## Etapa 3 — Diagrama de classes

Arquivo: `diagrama-de-classes.puml`

```plantuml
@startuml diagrama-de-classes
title Diagrama de Classes - Sistema de Biblioteca

skinparam classAttributeIconSize 0

class Livro {
  - titulo : String
  - autor : String
  - isbn : String
  + cadastrarLivro() : void
  + consultarLivro(titulo : String) : void
  + atualizarDados() : void
}

class Exemplar {
  - codigo : int
  - disponivel : boolean
  + verificarDisponibilidade() : boolean
  + marcarEmprestado() : void
  + marcarDisponivel() : void
}

class Usuario {
  - nome : String
  - matricula : String
  - autorizado : boolean
  + consultarLivros() : void
  + verificarAutorizacao() : boolean
}

class Emprestimo {
  - dataEmprestimo : Date
  - dataDevolucaoPrevista : Date
  - dataDevolucaoReal : Date
  + registrarEmprestimo() : void
  + registrarDevolucao() : void
  + calcularDataDevolucao() : Date
  + estaAtrasado() : boolean
}

Livro "1" *-- "1..*" Exemplar : possui >
Usuario "1" -- "0..*" Emprestimo : realiza >
Exemplar "1" -- "0..*" Emprestimo : é objeto de >

note right of Emprestimo
  Cada empréstimo liga exatamente
  um usuário a exatamente um exemplar.
  Um exemplar só pode ter um
  empréstimo ativo por vez; os demais
  são registros do histórico.
end note

@enduml
```

**Explicação das classes:** `Livro` é a obra (título, autor, ISBN), enquanto
`Exemplar` é cada cópia física dessa obra, identificada por um código e com
um atributo que diz se está disponível. Separar as duas classes é o ponto
central da modelagem: empresta-se um exemplar, não a obra. `Usuario` guarda
nome, matrícula e se está autorizado. `Emprestimo` registra as datas: a do
empréstimo, a prevista para devolução (usada para detectar atraso) e a real
(preenchida só na devolução).

### Respostas às questões

**1. Quais métodos cada classe deverá possuir?**

- **Livro:** `cadastrarLivro()`, `consultarLivro(titulo)` e
  `atualizarDados()`.
- **Exemplar:** `verificarDisponibilidade()`, `marcarEmprestado()` e
  `marcarDisponivel()`.
- **Usuario:** `consultarLivros()` e `verificarAutorizacao()`.
- **Emprestimo:** `registrarEmprestimo()`, `registrarDevolucao()`,
  `calcularDataDevolucao()` e `estaAtrasado()`.

**2. Qual é o relacionamento entre Livro e Exemplar?**

É uma **composição** de um para muitos: um `Livro` possui um ou vários
`Exemplar`es, e cada exemplar pertence a um único livro. Usa-se composição
(losango preenchido do lado do `Livro`) porque o exemplar não faz sentido
sem a obra à qual pertence. Se a disciplina preferir tratar como associação
simples, a multiplicidade continua a mesma: `1` para `1..*`.

**3. Qual é o relacionamento entre Usuário e Empréstimo?**

É uma **associação** de um para muitos: um `Usuario` realiza vários
`Emprestimo`s ao longo do tempo, e cada empréstimo pertence a um único
usuário.

**4. Um usuário pode ter vários empréstimos?**

Sim. Ele pode ter nenhum, um ou vários empréstimos, respeitadas as regras da
biblioteca (estar autorizado e só pegar exemplares disponíveis).

**5. Como representar as multiplicidades entre as classes?**

A multiplicidade é escrita nas pontas de cada linha de relacionamento,
indicando quantos objetos de uma classe podem se ligar a um objeto da outra:

- `Livro 1` — `1..* Exemplar`: um livro tem pelo menos um exemplar; cada
  exemplar é de exatamente um livro.
- `Usuario 1` — `0..* Emprestimo`: um usuário pode ter de nenhum a vários
  empréstimos; cada empréstimo é de exatamente um usuário.
- `Exemplar 1` — `0..* Emprestimo`: um exemplar pode aparecer em vários
  empréstimos ao longo do histórico, mas só um ativo por vez; cada
  empréstimo envolve exatamente um exemplar.

---

## Etapa 4 — Diagrama de sequência

Arquivo: `diagrama-de-sequencia.puml`

```plantuml
@startuml diagrama-de-sequencia
title Diagrama de Sequência - Realizar Empréstimo

actor "Usuário" as Usuario
participant "Sistema" as Sistema
participant ":Exemplar" as Exemplar
participant ":Emprestimo" as Emprestimo

Usuario -> Sistema : 1: solicitarEmprestimo(exemplar)
Sistema -> Exemplar : 2: verificarDisponibilidade()
Exemplar --> Sistema : disponivel : boolean

alt exemplar disponível
  Sistema -> Sistema : 3: verificarAutorizacao(usuario)
  alt usuário autorizado
    Sistema -> Emprestimo : 4: registrarEmprestimo(usuario, exemplar)
    Sistema -> Exemplar : 5: marcarEmprestado()
    Sistema --> Usuario : 6: confirmarEmprestimo()
  else usuário não autorizado
    Sistema --> Usuario : informarNaoAutorizado()
  end
else exemplar indisponível
  Sistema --> Usuario : informarIndisponibilidade()
end

@enduml
```

**Participantes:**

- **Usuário:** ator que solicita o empréstimo.
- **Sistema:** coordena o processo (verifica disponibilidade e autorização,
  registra e confirma).
- **Exemplar:** objeto que informa se está disponível e muda de estado.
- **Emprestimo:** objeto criado para registrar a operação.

**Mensagens:**

| Passo | Mensagem | Descrição |
|-------|----------|-----------|
| 1 | Usuário → Sistema | `solicitarEmprestimo(exemplar)`: o usuário solicita o empréstimo do exemplar. |
| 2 | Sistema → Exemplar | `verificarDisponibilidade()`: o sistema consulta o exemplar, que retorna se está disponível. |
| 3 | Sistema → Sistema | `verificarAutorizacao(usuario)`: o sistema confere se o usuário está autorizado (mensagem reflexiva, do sistema para ele mesmo). |
| 4 | Sistema → Emprestimo | `registrarEmprestimo(usuario, exemplar)`: cria o registro do empréstimo. |
| 5 | Sistema → Exemplar | `marcarEmprestado()`: o exemplar deixa de estar disponível. |
| 6 | Sistema → Usuário | `confirmarEmprestimo()`: o sistema confirma a operação (retorno). |
| Alt. | Sistema → Usuário | `informarIndisponibilidade()`: se o exemplar não está disponível, o fluxo termina aqui, sem verificar autorização nem registrar empréstimo. |
| Alt. | Sistema → Usuário | `informarNaoAutorizado()`: se o usuário não está autorizado, nenhum empréstimo é registrado. |

**Fluxos:**

- **Fluxo principal (exemplar disponível e usuário autorizado):** o sistema
  verifica a autorização, registra o empréstimo, marca o exemplar como
  emprestado e confirma a operação (passos 3 a 6).
- **Fluxo alternativo (exemplar indisponível):** o sistema informa a
  indisponibilidade ao usuário e encerra o processo, sem registrar
  empréstimo. O bloco `alt` do diagrama representa exatamente essa escolha
  entre caminhos.

---

## Resumo das decisões de modelagem (para revisão)

1. **Livro ≠ Exemplar:** a obra é uma só; as cópias físicas são várias e são
   elas que circulam. É por isso que o empréstimo se liga ao `Exemplar`.
2. **Emprestimo é uma classe, não só uma ligação:** ele tem dados próprios
   (datas) e comportamento próprio (calcular devolução, detectar atraso).
3. **Multiplicidade `0..*`:** significa "nenhum ou vários" — um usuário novo
   ainda não tem empréstimos, e um exemplar novo também não.
4. **Ordem das verificações na sequência:** primeiro a disponibilidade,
   depois a autorização; se qualquer uma falhar, nada é registrado.
