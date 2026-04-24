# Controle de Despesas em Java

Sistema de controle financeiro pessoal via terminal, desenvolvido para praticar operações matemáticas com listas, enums e agrupamento por categoria em Java.

## 📋 Funcionalidades

- Cadastrar despesa (id, descrição, valor, categoria)
- Listar todas as despesas
- Calcular o total gasto
- Calcular o total gasto por categoria
- Deletar despesa

## 🏗️ Estrutura do projeto

- **Despesas** — modelo/entidade da despesa
- **CategoriaDespesa** — enum com as categorias disponíveis e conversão por código
- **DespesasRepository** — responsável pelo armazenamento dos dados em memória
- **DespesasService** — contém as regras de negócio
- **Main** — ponto de entrada e interface com o usuário via terminal

## ▶️ Como rodar

1. Clone o repositório:
   git clone https://github.com/ViniciusAlvesSousa/java-controle-despesa-console.git

2. Compile os arquivos:
   javac *.java

3. Execute:
   java Main

## 🛠️ Tecnologias

- Java 17.0.8

## 📚 O que aprendi

- Uso de `enum` com atributos e métodos (`fromCodigo()` para converter entrada do usuário)
- `BigDecimal` para representar valores monetários com precisão
- Imutabilidade do `BigDecimal` — necessidade de reatribuir com `total = total.add(...)`
- Operações matemáticas com listas (soma total e soma por critério)
- Agrupamento por categoria usando enum como filtro
- Tratamento de exceções com `try/catch` e `IllegalArgumentException`
- Comparação de enums com `==`

## 🔜 Próximos passos

- Refazer o projeto utilizando Spring Boot
- Criar uma API REST