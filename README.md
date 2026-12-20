# Controle de Estoque

Aplicação de console em Java para controlar o estoque de vários produtos: cadastro, remoção, entrada e saída de itens, consulta de quantidade e cálculo do valor em estoque.

## Funcionalidades

- Cadastrar vários produtos (nome, preço e quantidade), cada um com um ID gerado automaticamente
- Listar os produtos cadastrados
- Remover um produto escolhido pelo ID
- Adicionar e retirar itens do estoque de um produto
- Consultar a quantidade em estoque de um produto
- Calcular o valor em estoque de um produto ou de todo o estoque
- Validação de entrada: letras no lugar de números, valores negativos e nome vazio são recusados

## Menu

```
1 - Cadastrar produtos
2 - Remover produto
3 - Adicionar estoque
4 - Retirar estoque
5 - Mostrar valor montante do produto em estoque
6 - Mostrar valor montante de todo o estoque
7 - Mostrar a quantidade em estoque
8 - Exibir estoque
9 - Sair
```

Nas opções que pedem um produto, digite o ID ou `-1` para voltar ao menu.

## Estrutura

| Classe | Responsabilidade |
|---|---|
| `Produto` | Dados e regras de um produto (nome, preço, quantidade, ID) |
| `Estoque` | Guarda a lista de produtos e oferece cadastrar, listar, buscar por ID, remover e calcular valores |
| `Aplicacao` | Menu, leitura e validação das entradas do usuário |

## Como executar

**Requisitos:** JDK 17 ou superior (o projeto usa `String.isBlank()`, que exige Java 11 ou mais).

1. Clone o repositório:
   ```
   git clone https://github.com/rafankg/ControledeEstoque.git
   ```
2. Abra o projeto no IntelliJ IDEA.
3. Em `File > Project Structure`, confira se o SDK é o JDK 17 ou superior.
4. Execute a classe `Aplicacao`.

## Conceitos aplicados

- Orientação a objetos e encapsulamento
- Separação de responsabilidades em três classes: `Produto`, `Estoque` e `Aplicacao`
- Coleções: `ArrayList` e `List.copyOf` para não expor a lista interna
- Tratamento de exceções com `try/catch` e `IllegalArgumentException`
- Validação de entrada e uso de `Locale` para aceitar vírgula como separador decimal

## Limitações conhecidas

- Os dados ficam só na memória e são perdidos ao fechar o programa
- O preço usa `double`; para valores monetários o recomendado é `BigDecimal`
- O ID é gerado por um contador estático em `Produto`

## Próximos passos

- [x] Trabalhar com vários produtos
- [x] Separar a lista de produtos em uma classe `Estoque`
- [ ] Criar exceções próprias (`EstoqueInsuficienteException`, `ProdutoNaoEncontradoException`)
- [ ] Salvar os dados em arquivo e em banco de dados
- [ ] Adicionar testes com JUnit
- [ ] Usar `BigDecimal` para valores monetários
- [ ] Diagrama de classes