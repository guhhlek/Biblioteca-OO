# 📚 Projeto Biblioteca em Java

Este projeto implementa um sistema simples de gerenciamento de livros utilizando conceitos de Programação Orientada a Objetos (POO) em Java.

---

## 🧱 Estrutura

- `Livro.java`: Representa um livro com atributos como título, autor, ano, preço e disponibilidade.
- `Biblioteca.java`: Gerencia um conjunto de livros (adicionar, listar, buscar, somar valores).
- `Main.java`: Classe principal que executa o sistema com exemplos práticos.

---

## 🔧 Funcionalidades

### Classe `Livro`
- `emprestarLivro()`: Marca o livro como emprestado, se estiver disponível.
- `devolverLivro()`: Torna o livro disponível novamente.
- `obterIdade()`: Calcula quantos anos o livro tem.
- `aplicarDesconto(percentual)`: Aplica um desconto no preço do livro.
- `toString()`: Mostra uma descrição legível do livro.

### Classe `Biblioteca`
- `adicionarLivro(Livro livro)`: Adiciona um livro à biblioteca.
- `buscarPorTitulo(String titulo)`: Retorna o livro correspondente ao título buscado.
- `listarLivros()`: Lista todos os livros da biblioteca.
- `calcularValorTotal()`: Soma os preços de todos os livros cadastrados.

---

## ▶️ Como executar

### 1. Pré-requisitos
- Java instalado no seu sistema. Você pode verificar com:
  ```bash
  java -version
