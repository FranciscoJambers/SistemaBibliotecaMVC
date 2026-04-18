# Sistema de Controle de Biblioteca Escolar - MVC

## Descrição
Versão refatorada do sistema de biblioteca escolar utilizando o padrão MVC.

O sistema permite:
- cadastrar livros
- cadastrar alunos
- registrar empréstimos
- registrar devoluções
- impedir empréstimo sem disponibilidade
- consultar livros emprestados no momento
- consultar alunos com livros em aberto

## Tabelas identificadas

### Livro
- id
- titulo
- autor
- quantidadeDisponivel

### Aluno
- id
- nome
- turma

### Emprestimo
- id
- livro_id
- aluno_id
- dataEmprestimo
- devolvido
- dataDevolucao

## Regras de negócio identificadas
- Não permitir cadastrar livro com título vazio
- Não permitir cadastrar livro com quantidade negativa
- Não permitir emprestar livro sem quantidade disponível
- Registrar empréstimo e devolução corretamente
- Consultar livros emprestados no momento
- Consultar alunos com empréstimos em aberto

## Estrutura do projeto
- model: classes de domínio
- controller: regras e controle do sistema
- view: exibição das informações
- Main: simulação do funcionamento
