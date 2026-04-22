# JAVA OOP

## Ana Beatriz e Betânia | Técnico de informática 2025/2026

### Formador: Frederico Calor | Abril/2026

#### Proposta:
Uma Biblioteca onde se têm usuários e um array com livros. Os usuários podem emprestar ou devolver livros e pode-se listar quantos livros há disponíveis.

#### Instruções:
No terminal, compile:
```bash
javac Biblioteca.java Usuario.java Livros.java Main.java
```

E a seguir:
```bash
java Main
```

#### Resultado:
Primeiro aparecerão os dois livros cadastrados:
```bash
--- LIVROS DISPONÍVEIS NA BIBLIOTECA ---
Titulo: Java para Iniciantes | Autor: Herbert Schildt [Disponível]
Titulo: Código Limpo | Autor: Robert Martin [Disponível]
```

Depois, iremos tentar o empréstimo do primeiro livro para o primeiro usuário e o segundo livro para o segundo usuário criado. 
```bash
--- Testando Empréstimo ---
SUCESSO: Beatriz levantou o livro 'Java para Iniciantes'.
SUCESSO: Betania levantou o livro 'Código Limpo'.
```

O que nos deixa automaticamente sem nenhum livro na bilioteca, então a segunda consulta retorna 0 livros.
```bash
--- LIVROS DISPONÍVEIS NA BIBLIOTECA ---
```

Testaremos a devolução. Primeiro do primeiro livro e do primiro usuário e depois do primeiro livro com o segundo usuário (teste de erro, pois o segundo usuário está com o segundo livro)
```bash
--- Testando Devolução ---
SUCESSO: Livro 'Java para Iniciantes' devolvido por Beatriz.
ERRO: O usuário Betania não possui o livro Java para Iniciantes.
```

E por fim, realizamos uma última consulta, para verificar que o segundo livro (que não foi devolvido pelo segundo usuário) ainda se encontra indisponível, fazendo com que apareça somente um livro disponível. 
```bash
--- LIVROS DISPONÍVEIS NA BIBLIOTECA ---
Titulo: Java para Iniciantes | Autor: Herbert Schildt [Disponível]
```
