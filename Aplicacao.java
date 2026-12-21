package ControledeEstoque;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Locale;
import java.util.List;

public class Aplicacao {
    public static double lerDouble(Scanner scanner, String mensagem){
        while (true ){
            try {
                System.out.print(mensagem);
                double n1 = scanner.nextDouble();
                scanner.nextLine();
                return n1;
            } catch (InputMismatchException e){
                System.out.println("Letras não são aceitas, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static double doublePositivo (Scanner scanner, String mensagem){
        double entrada = lerDouble(scanner, mensagem); // valida se é numero, se for letra pede novamente.
        while (entrada <= 0){
            System.out.println("o valor digitado precisa ser positivo e maior que zero. Tente novamente. ");
            entrada = lerDouble(scanner,mensagem); // repete o ciclo de pedir outro numero para o usuário.

        } return entrada;
    }
    public static long lerLong(Scanner scanner, String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                long n2 = scanner.nextLong();
                scanner.nextLine();
                return n2;
            } catch (InputMismatchException e) {
                System.out.println("Letras não são aceitas, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static long longpositivo(Scanner scanner, String mensagem) {
        long valor = lerLong(scanner, mensagem);
        while (valor < 0) {
            System.out.println("o valor não é válido, precisa ser positivo.");
            valor = lerLong(scanner, mensagem);
        }
        return valor;
    }
    public static int lerInt(Scanner scanner, String mensagem){
        while (true ){
            try {
                System.out.print(mensagem);
                int n1 = scanner.nextInt();
                scanner.nextLine();
                return n1;
            } catch (InputMismatchException e){
                System.out.println("Letras não são aceitas, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static int intPositivo (Scanner scanner, String mensagem){
        int entrada = lerInt(scanner, mensagem);
        while (entrada <= 0){
            System.out.println("O valor digitado precisa ser maior que zero. Tente novamente. ");
            entrada = lerInt(scanner,mensagem);




        } return entrada;
    }

    public static boolean consultaLista(Estoque estoque) {
        List<Produto> produtos = estoque.listarProdutos();


        if (produtos.isEmpty()) {
            System.out.println("Não há produtos cadastrados.");
            return false;
        } else {
            for (Produto produto : produtos) {
                produto.exibirDados();
            }
        }
        return true;
    }

    public static long longMaiorQueZero(Scanner scanner, String mensagem) {


        long valor = lerLong(scanner, mensagem);


        while (valor <= 0) {
            System.out.println("A quantidade precisa ser maior que zero. Tente novamente.");
            valor = lerLong(scanner, mensagem);
        }


        return valor;
    }
    public static void cadastrarProduto(Scanner scanner, Estoque estoque){
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));
        System.out.print("Digite o nome do produto: ");
        String nomeDigitado = scanner.nextLine();
        while (nomeDigitado.isBlank()){
            System.out.println("O nome não pode estar vazio.");
            System.out.print("Digite o nome do produto: ");
            nomeDigitado = scanner.nextLine();
        }
        double precoDigitado = doublePositivo(scanner, "Digite o preço do produto: ex: 12,90 ");
        long quantidadeDigitada = longpositivo(scanner, "Digite a quantidade do produto: ");
        Produto produto = new Produto(
                nomeDigitado,
                precoDigitado,
                quantidadeDigitada);


        estoque.cadastrarProduto(produto);
        System.out.println("Produto "+ produto.getNome() + " cadastrado com sucesso");
    }
    public static Produto constIndice(Scanner scanner, Estoque estoque, String... mensagem){
        if (consultaLista(estoque) == false){
            return null;
        }
        String texto = "Digite o ID do produto";


        if (mensagem.length > 0){
            texto = mensagem[0];
        }
        texto = texto + " (-1 para voltar ao menu): ";


        //condicao é sempre verdadeira até alguma das condições interromper.
        while (true) {
            int id = lerInt(scanner, texto);
            if (id == -1) {
                return null;
            }


            Produto produtoSelecionado = estoque.buscarId(id);
            if (produtoSelecionado != null) {
                return produtoSelecionado;
            }


            System.out.println("Produto não encontrado. Digite um ID válido.");


        }}
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.forLanguageTag("pt-BR"));
        Estoque estoque = new Estoque();


        int opcao = 0;




        while (opcao != 9) {
            System.out.println("1 - Cadastrar produtos");
            System.out.println("2 - Remover produto");
            System.out.println("3 - Adicionar estoque");
            System.out.println("4 - Retirar estoque");
            System.out.println("5 - Mostrar valor montante do produto em estoque");
            System.out.println("6 - Mostrar valor montante de todo o estoque");
            System.out.println("7 - Mostrar a quantidade em estoque");
            System.out.println("8 - Exibir estoque ");
            System.out.println("9 - Sair");


            opcao = intPositivo(scanner, "Digite a opção desejada: ");


            if (opcao <= 0 || opcao > 9) {
                System.out.println("Entrada inválida tente novamente.");
            } else {
                // a variável precisa existir antes do loop
                switch (opcao) {
                    case 1:
                        cadastrarProduto(scanner, estoque);
                        break;
                    case 2:{
                        Produto produtoSelecionado  = constIndice(scanner, estoque);
                        if (produtoSelecionado == null){
                            break;
                        }
                        estoque.removerProduto(produtoSelecionado);
                        System.out.println("Produto " + produtoSelecionado.getNome() + " removido com sucesso.");
                        break;


                    }
                    case 3: {
                        Produto produtoSelecionado  = constIndice(scanner, estoque);
                        if (produtoSelecionado == null){
                            break;
                        }
                        long quantidadeAdicionar = longMaiorQueZero(scanner, "Quantos itens deseja adicionar? ");
                        produtoSelecionado.adicionarEstoque(quantidadeAdicionar);
                        System.out.println("quantidade do estoque atualizada: " + produtoSelecionado.getQtdEstoque());
                        break;
                    }


                    case 4: {
                        Produto produtoSelecionado  = constIndice(scanner, estoque);
                        if (produtoSelecionado == null){
                            break;
                        }
                        System.out.println("Estoque atual do produto: " + produtoSelecionado.getQtdEstoque());
                        long quantidadeRetirar = longMaiorQueZero(scanner, "Quantos itens voce quer retirar? ");
                        try {
                            produtoSelecionado.retirarEstoque(quantidadeRetirar);
                            System.out.println("valor atualizado: " + produtoSelecionado.getQtdEstoque());
                        } catch (EstoqueInsuficienteException e){
                            System.out.println(e.getMessage());
                        }
                        break;
                    }


                    case 5: {
                        Produto produtoSelecionado  = constIndice(scanner, estoque);
                        if (produtoSelecionado == null){
                            break;
                        }
                        double valorProduto = estoque.calcularEstoque(produtoSelecionado);
                        System.out.printf("Valor em estoque do produto %s: R$ %.2f%n", produtoSelecionado.getNome(), valorProduto);
                        break;
                    } case 6: {
                        consultaLista(estoque);
                        double valorMontante = estoque.calcularEstoqueTodo();
                        System.out.printf("O valor montante no estoque de todos os produtos é de R$ %.2f%n",valorMontante);
                        break;


                    }


                    case 7: {
                        Produto produtoSelecionado  = constIndice(scanner, estoque);
                        if (produtoSelecionado == null){
                            break;
                        }
                        System.out.println("Quantidade disponível em estoque: " + produtoSelecionado.getQtdEstoque());
                        break;
                    }
                    case 8: {
                        consultaLista(estoque);
                        break;
                    }
                    case 9:
                        System.out.println("Programa encerrado");
                        break;
                    default:
                        System.out.println("Opção inválida. ");
                }




            }
        }




    }
}
