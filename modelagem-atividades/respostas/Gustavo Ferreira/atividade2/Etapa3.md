# Etapa 3 – Diagrama de Classes (Questões)

## 1. Quais métodos cada classe deverá possuir?
Os métodos dependem das responsabilidades de cada classe no sistema de biblioteca e seguem o padrão do exemplo (`+ nomeMetodo() : tipoRetorno`):

* **Livro**
  * `+ consultarDados() : void`
  * `+ atualizarCadastro() : void`
  * `+ consultarDisponibilidade() : int`
* **Exemplar**
  * `+ estaDisponivel() : boolean`
  * `+ marcarEmprestado() : void`
  * `+ marcarDisponivel() : void`
* **Usuário**
  * `+ consultarDados() : void`
  * `+ atualizarCadastro() : void`
  * `+ realizarEmprestimo(exemplar : Exemplar) : Empréstimo`
* **Empréstimo**
  * `+ registrarEmprestimo() : void`
  * `+ registrarDevolucao(data : LocalDate) : void`
  * `+ estaAtrasado(dataAtual : LocalDate) : boolean`

## 2. Qual é o relacionamento entre Livro e Exemplar?
É um relacionamento de **agregação** (ou **composição**, conforme a modelagem do ciclo de vida do acervo), no qual um `Livro` reúne/possui vários exemplares físicos (`Exemplar`) que compartilham os mesmos dados bibliográficos (`titulo`, `autor`, `isbn`), mas possuem controlo individual de código e disponibilidade.

## 3. Qual é o relacionamento entre Usuário e Empréstimo?
É uma **associação** (por exemplo, *"realiza"*): o `Usuário` solicita e efetua registos de `Empréstimo` no sistema, enquanto cada `Empréstimo` fica vinculado a um `Usuário` específico para controlo de prazos e devoluções.

## 4. Um usuário pode ter vários empréstimos?
**Sim.** Um usuário pode realizar vários empréstimos ao longo do tempo (e, dependendo da regra de negócio da biblioteca, até ter mais de um empréstimo ativo em simultâneo, desde que respeite os limites e não tenha pendências bloqueadoras).

## 5. Como representar as multiplicidades entre as classes?
As multiplicidades são escritas nas extremidades das linhas de ligação entre as classes no diagrama UML:

* **`1` para `1..*` (entre `Livro` e `Exemplar`):** cada livro possui **um ou mais** exemplares (`1..*`).
* **`1` para `0..*` (entre `Usuário` e `Empréstimo`):** um usuário pode ter **zero ou vários** empréstimos (`0..*`), e cada empréstimo pertence a **um** usuário (`1`).
* **`1` para `0..*` (entre `Exemplar` e `Empréstimo`):** um exemplar pode aparecer em **zero ou vários** empréstimos ao longo do histórico (`0..*`), correspondendo a **um** exemplar (`1`) por empréstimo.