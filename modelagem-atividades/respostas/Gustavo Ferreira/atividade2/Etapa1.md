# Etapa 1 – Identificação dos Requisitos

## Situação-Problema
Uma instituição de ensino deseja desenvolver um sistema informatizado para gerenciar sua biblioteca. Atualmente, os empréstimos são registrados manualmente, dificultando o controle dos livros disponíveis, dos usuários cadastrados e das datas de devolução.

O novo sistema deverá permitir que os usuários consultem livros, realizem empréstimos e devoluções. O bibliotecário deverá cadastrar livros, controlar exemplares e consultar empréstimos em atraso.

---

## 1. Principal problema que o sistema pretende resolver
O registro manual dos empréstimos dificulta o controle confiável dos livros disponíveis, dos usuários cadastrados e das datas de devolução. O sistema visa informatizar esse fluxo para centralizar e automatizar o controle do acervo, dos usuários e das movimentações (empréstimos, devoluções e atrasos).

## 2. Atores que interagirão com o sistema
* **Usuário (leitor/aluno):** consulta o acervo e realiza empréstimos e devoluções.
* **Bibliotecário:** cadastra livros, controla exemplares e consulta empréstimos em atraso.

## 3. Requisitos Funcionais (RF)
* **RF01 – Consultar livros:** permitir que o usuário pesquise e visualize livros no acervo.
* **RF02 – Realizar empréstimo:** permitir o registro do empréstimo de um exemplar a um usuário, atualizando a disponibilidade e a data de devolução.
* **RF03 – Realizar devolução:** permitir o registro da devolução de um exemplar emprestado e atualizar sua disponibilidade no acervo.
* **RF04 – Cadastrar livros:** permitir que o bibliotecário inclua novos livros no catálogo do sistema.
* **RF05 – Controlar exemplares:** permitir que o bibliotecário gerencie as cópias/exemplares de cada livro e seu status (disponível, emprestado, etc.).
* **RF06 – Consultar empréstimos em atraso:** permitir que o bibliotecário liste os empréstimos cuja data de devolução já venceu.

## 4. Requisitos Não Funcionais (RNF)
* **RNF01 – Usabilidade:** interface simples e intuitiva tanto para o atendimento rápido do bibliotecário quanto para a consulta dos usuários.
* **RNF02 – Confiabilidade e integridade dos dados:** garantir que o estado dos exemplares (disponível/emprestado) e as datas de devolução sejam persistidos com consistência, sem perda ou duplicidade indevida de registros.

## 5. Regras de Negócio (RN) para o empréstimo de livros
* **RN01 – Disponibilidade do exemplar:** apenas exemplares com status disponível podem ser emprestados; ao serem emprestados, passam a constar como indisponíveis/emprestados até a devolução.
* **RN02 – Cadastro prévio do usuário:** o empréstimo só deve ser permitido para usuários devidamente cadastrados no sistema.
* **RN03 – Prazo de devolução e identificação de atraso:** cada empréstimo deve definir uma data prevista de devolução; caso não seja devolvido até essa data, o empréstimo passa a ser considerado em atraso para consulta do bibliotecário.
* **RN04 – Controle de pendências/atrasos (regra complementar usual):** o sistema pode bloquear novos empréstimos para usuários com empréstimos em atraso, caso a política da biblioteca exija regularização prévia.