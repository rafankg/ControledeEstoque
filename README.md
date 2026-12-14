# Controle de Estoque

Aplicação de console em Java para controlar o estoque de um produto: cadastro, consulta, entrada e saída de itens e cálculo do valor total em estoque.

## Funcionalidades

- Cadastrar um produto (nome, preço e quantidade)
- Exibir os dados do produto
- Adicionar e retirar itens do estoque
- Calcular o valor total em estoque

## Como executar

Abra o projeto no IntelliJ e execute a classe `Aplicacao`.

Ou, pelo terminal, na pasta que contém `ControledeEstoque`:

```bash
javac ControledeEstoque/*.java
java ControledeEstoque.Aplicacao
```

## Conceitos aplicados

- Orientação a objetos e encapsulamento
- Tratamento de exceções com `try/catch`
- Validação de entrada
- Separação de responsabilidades: `Produto` (regras) e `Aplicacao` (interação com o usuário)

## Próximos passos

- [ ] Trabalhar com vários produtos
- [ ] Salvar os dados em arquivo e em banco de dados
- [ ] Adicionar testes com JUnit
