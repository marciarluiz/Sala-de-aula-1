# Atividade 2 — Modelagem UML

Aluna: Janaina Gabrielly Barbosa Farias

Disciplina: Modelagem e Análise de Sistemas

---

## Exercício 1 — Classe Carro

### 1. Do diagrama para o código

O exercício pedia para transformar o diagrama UML da classe Carro em uma classe Java e depois criar um objeto na classe Main. Os atributos `modelo` e `ano` ficaram privados (o sinal de `-` no diagrama), e o construtor e os métodos ficaram públicos (o sinal de `+`).

```java
public class Carro {
    private String modelo;
    private int ano;

    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public void ligar() {
        System.out.println("O carro está ligado!");
    }
}
```

### 2. Objeto na classe Main

```java
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Corolla", 2026);

        System.out.println("Modelo: " + carro.getModelo());
        carro.ligar();
    }
}
```

Quando rodei, apareceu `Modelo: Corolla` e depois `O carro está ligado!`. Os arquivos estão na pasta `carro`.

---

## Exercício 2 — Modelagem de um Sistema de Biblioteca

## Etapa 1 — Identificação dos requisitos

### 1. Principal problema

Hoje os empréstimos da biblioteca são registrados na mão. Por causa disso fica difícil saber quais livros estão disponíveis, quais usuários estão cadastrados e quando cada livro precisa ser devolvido. O sistema vem para organizar tudo isso em um lugar só.

### 2. Atores

Os atores são o **usuário**, que consulta os livros, pega emprestado e devolve, e o **bibliotecário**, que cadastra os livros, controla os exemplares e consulta os empréstimos que estão atrasados.

### 3. Requisitos funcionais

- **RF01:** o sistema deve permitir que o usuário consulte os livros.
- **RF02:** o sistema deve permitir que o usuário realize o empréstimo de um exemplar.
- **RF03:** o sistema deve permitir que o usuário devolva um exemplar.
- **RF04:** o sistema deve permitir que o bibliotecário cadastre livros.
- **RF05:** o sistema deve permitir que o bibliotecário controle os exemplares de cada livro.
- **RF06:** o sistema deve permitir que o bibliotecário consulte os empréstimos em atraso.

### 4. Requisitos não funcionais

- **RNF01 (usabilidade):** a interface precisa ser simples, para que qualquer usuário consiga usar sem precisar de treinamento.
- **RNF02 (segurança):** só o bibliotecário, depois de fazer login, pode cadastrar livros e ver os atrasos.

### 5. Regras de negócio do empréstimo

- O empréstimo só pode ser feito se o exemplar estiver disponível.
- O usuário precisa estar cadastrado e não pode ter livro atrasado.
- Cada usuário pode ficar com um número máximo de livros ao mesmo tempo (considerei 3).
- Todo empréstimo tem uma data de devolução (considerei 7 dias depois do empréstimo).
- Quando o exemplar é emprestado ele fica indisponível, e quando é devolvido volta a ficar disponível.
- O empréstimo está em atraso quando a data de hoje passa da data de devolução.

Os valores de 3 livros e 7 dias fui eu que escolhi, porque o enunciado não fala.

---

## Etapa 2 — Diagrama de casos de uso

![Diagrama de casos de uso](diagrama-casos-de-uso.png)

No diagrama o usuário aparece ligado a consultar livros, realizar empréstimo e devolver exemplar. O bibliotecário aparece ligado a cadastrar livro e consultar empréstimos em atraso. O arquivo editável é o `diagrama-casos-de-uso.puml`.

---

## Etapa 3 — Diagrama de classes

![Diagrama de classes](diagrama-de-classes.png)

As classes são Livro, Exemplar, Usuario e Emprestimo, com os atributos que o slide sugeriu. Os atributos ficaram privados (`-`) e os métodos públicos (`+`). O arquivo editável é o `diagrama-de-classes.puml`.

### 1. Quais métodos cada classe deverá possuir?

- **Livro:** cadastrarLivro(), consultarLivro() e exibirDetalhes().
- **Exemplar:** verificarDisponibilidade(), emprestar() e devolver().
- **Usuario:** consultarLivros() e podeEmprestar().
- **Emprestimo:** registrarEmprestimo(), registrarDevolucao() e verificarAtraso().

### 2. Relacionamento entre Livro e Exemplar

É uma associação. Um livro pode ter vários exemplares (a biblioteca pode ter 3 cópias do mesmo livro), e cada exemplar é sempre de um livro só. Então fica 1 para 1..*.

### 3. Relacionamento entre Usuário e Empréstimo

Também é uma associação: o usuário realiza os empréstimos, e cada empréstimo pertence a um único usuário.

### 4. Um usuário pode ter vários empréstimos?

Pode sim. Um usuário pode ter nenhum, um ou vários empréstimos, então fica 1 para 0..*. Já cada empréstimo é de um usuário só.

### 5. Como representar as multiplicidades?

Colocando os números nas pontas da linha de associação, do lado de cada classe. No meu diagrama ficou assim:

- Livro **1** — **1..*** Exemplar
- Usuario **1** — **0..*** Emprestimo
- Exemplar **1** — **0..*** Emprestimo (um exemplar pode ser emprestado várias vezes ao longo do tempo, mas cada empréstimo é de um exemplar)

---

## Etapa 4 — Diagrama de sequência

![Diagrama de sequência](diagrama-de-sequencia.png)

O diagrama mostra o empréstimo de um exemplar. O usuário solicita o empréstimo e o sistema verifica a disponibilidade do exemplar. Se estiver disponível, o sistema verifica se o usuário está autorizado a emprestar. Estando tudo certo, o empréstimo é registrado e o sistema confirma a operação para o usuário.

Se o exemplar não estiver disponível, o sistema avisa o usuário que o exemplar está indisponível e o empréstimo não é feito. Também coloquei o caso do usuário não autorizado, em que o sistema nega o empréstimo. O arquivo editável é o `diagrama-de-sequencia.puml`.
