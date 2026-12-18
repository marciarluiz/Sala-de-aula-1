# Questões Teóricas — Atividades 11 a 20

Respostas das questões de Programação Orientada a Objetos e UML (estilo concursos), com justificativa curta de cada alternativa escolhida.

---

## Atividade 11 — Estilo FCC — 2020

**Enunciado resumido:** Na programação orientada a objetos, uma classe pode ser compreendida como o quê?

**Resposta: b) Um modelo que define atributos e comportamentos de objetos.**

**Justificativa:** A classe é o "molde" (modelo) a partir do qual os objetos são criados; ela define quais atributos (dados) e métodos (comportamentos) os objetos terão. A instância específica criada em execução é o objeto, não a classe (alternativa a). As demais alternativas não têm relação com o conceito.

## Atividade 12 — Estilo FGV — 2023

**Enunciado resumido:** Em um sistema bancário, o atributo `saldo` da classe `ContaBancaria` só pode ser alterado pelos métodos `depositar()` e `sacar()`. Que conceito isso representa?

**Resposta: c) Encapsulamento.**

**Justificativa:** Encapsulamento é esconder os dados internos do objeto (atributo privado) e controlar o acesso a eles por meio de métodos públicos, protegendo o estado do objeto de alterações indevidas. Não há reaproveitamento de código entre classes (herança), nem mesmo método com comportamentos diferentes (polimorfismo).

## Atividade 13 — Estilo VUNESP — 2022

**Enunciado resumido:** As classes `Professor` e `Aluno` compartilham atributos como `nome` e `cpf`, definidos em uma classe `Pessoa`. Que relacionamento é esse?

**Resposta: e) Herança.**

**Justificativa:** Quando uma classe aproveita atributos e métodos definidos em outra classe mais geral (`Pessoa`), dizemos que ela herda dessa classe — relação "é um" (um Professor é uma Pessoa; um Aluno é uma Pessoa). Composição, agregação e associação descrevem relações de "tem um"/ligação entre objetos, não de especialização.

## Atividade 14 — Estilo Instituto AOCP — 2024

**Enunciado resumido:** As classes `Cachorro` e `Gato` têm implementações diferentes do método `emitirSom()`. Como se chama o conceito de a mesma operação ter comportamentos diferentes conforme o objeto?

**Resposta: a) Polimorfismo.**

**Justificativa:** Polimorfismo ("muitas formas") permite que uma mesma chamada de método produza comportamentos diferentes dependendo do objeto que a recebe, geralmente por meio da sobrescrita (@Override) nas subclasses. As outras alternativas são conceitos de banco de dados ou de organização de código, sem relação com o caso.

## Atividade 15 — Estilo Cebraspe — 2021

**Enunciado resumido:** Sobre a UML (Unified Modeling Language), assinale a alternativa correta.

**Resposta: d) É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.**

**Justificativa:** A UML é uma linguagem de modelagem, não de programação: ela serve para desenhar e documentar a estrutura e o comportamento de sistemas por meio de diagramas padronizados. Ela não substitui Java/Python, não é só para bancos de dados nem para interfaces, e não é um compilador.

## Atividade 16 — Estilo FCC — 2022

**Enunciado resumido:** Em um diagrama de classes UML, os símbolos `+`, `-` e `#` representam, respectivamente, o quê?

**Resposta: b) Público, privado e protegido.**

**Justificativa:** Na UML, `+` indica visibilidade pública (public), `-` indica visibilidade privada (private) e `#` indica visibilidade protegida (protected) — a mesma convenção usada nos diagramas das atividades práticas.

## Atividade 17 — Estilo FGV — 2023

**Enunciado resumido:** Dada a classe UML `Aluno` com `- nome : String`, `- matricula : int`, `+ getNome() : String` e `+ estudar() : void`, o que é correto afirmar?

**Resposta: c) Os atributos são privados e os métodos apresentados são públicos.**

**Justificativa:** O sinal `-` antes de `nome` e `matricula` indica atributos privados, e o sinal `+` antes de `getNome()` e `estudar()` indica métodos públicos. Além disso, `estudar()` retorna `void` (nada), e `getNome()` é público e retorna uma `String`.

## Atividade 18 — Estilo VUNESP — 2024

**Enunciado resumido:** Um usuário pode realizar vários empréstimos (ou nenhum), e cada empréstimo pertence a um único usuário. Qual é a multiplicidade mais adequada no diagrama de classes?

**Resposta: a) 1 para 0..*.**

**Justificativa:** Do lado do usuário fica `1` (cada empréstimo tem exatamente um usuário) e do lado do empréstimo fica `0..*` (um usuário pode ter zero ou muitos empréstimos). As demais alternativas ou limitam a um único empréstimo, ou obrigam a existência de empréstimos, o que contraria o enunciado.

## Atividade 19 — Estilo Instituto Quadrix — 2023

**Enunciado resumido:** Qual alternativa relaciona corretamente os diagramas UML às suas finalidades?

**Resposta: e) Diagrama de casos de uso: representa funcionalidades e atores; diagrama de classes: representa classes e relacionamentos; diagrama de sequência: representa interações ao longo do tempo.**

**Justificativa:** Casos de uso mostram o que o sistema faz e quem o utiliza (atores); o diagrama de classes mostra a estrutura (classes, atributos, métodos e relacionamentos); e o diagrama de sequência mostra a troca de mensagens entre objetos ao longo do tempo. As outras alternativas trocam as finalidades dos diagramas.

## Atividade 20

**Enunciado resumido:** No código Java, `Cachorro extends Animal` e sobrescreve `emitirSom()` com `@Override` imprimindo "Au au!"; o `main` cria um `Cachorro` e chama `emitirSom()`. Qual é a alternativa correta?

**Resposta: b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.**

**Justificativa:** Com `extends`, `Cachorro` herda de `Animal`; ao redefinir `emitirSom()` com `@Override`, vale a implementação da subclasse para objetos `Cachorro`, por isso a saída é "Au au!". Não há erro de compilação (sobrescrever é permitido), `extends` não cria objetos (quem cria é o `new`) e o método da subclasse tem prioridade sobre o da superclasse, não o contrário.
