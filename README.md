# 📦 Sistema de Controle de Estoque em Java

## 📌 Descrição do Projeto

Este projeto foi desenvolvido em Java com foco em praticar os principais conceitos de Programação Orientada a Objetos (POO).
O sistema simula um controle de estoque de produtos, permitindo a criação e manipulação de diferentes tipos de produtos.

---

## 🎯 Objetivo

O objetivo do trabalho é aplicar os conceitos de:

* Herança
* Classe abstrata
* Métodos abstratos
* Polimorfismo
* Encapsulamento
* Uso de ArrayList

---

## 🧱 Estrutura do Projeto

O sistema é composto pelas seguintes classes:

* `Produto` → Classe abstrata base
* `ProdutoComum` → Produto simples
* `ProdutoPerecivel` → Produto com validade (dias para vencer)
* `ProdutoImportado` → Produto com taxa de importação
* `Main` → Classe principal com execução do sistema

---

## ⚙️ Funcionalidades

O sistema permite:

* Cadastrar produtos do tipo:

  * Comum
  * Perecível
  * Importado
* Listar todos os produtos cadastrados
* Exibir:

  * Nome
  * Preço
  * Quantidade
  * Valor total em estoque
* Calcular o valor total geral do estoque

---

## 💡 Conceitos Aplicados

* **Herança:** classes filhas herdando de `Produto`
* **Polimorfismo:** uso de `ArrayList<Produto>` para armazenar diferentes tipos de objetos
* **Classe Abstrata:** `Produto` define estrutura base
* **Método Abstrato:** `calcularValorEstoque()`
* **Encapsulamento:** atributos protegidos/privados
* **Sobrescrita:** métodos `@Override` nas classes filhas

---

## 🛠️ Tecnologias

* Java
* IDE: Visual Studio Code

---

## 👨‍💻 Autor

- Davi Cavalcante
- Miguel Waltz

---
