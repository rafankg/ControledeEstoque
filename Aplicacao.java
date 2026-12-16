package ControledeEstoque;


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;


public class Aplicacao {
    public static double lerDouble(Scanner scanner, String mensagem){
        while (true ){
            try {
                System.out.print(mensagem);
                double n1 = scanner.nextDouble();
                scanner.nextLine();
                return n1;
            } catch (InputMismatchException e){
                System.out.println("entrada inválida, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static double doublePositivo (Scanner scanner, String mensagem){
        double entrada = lerDouble(scanner, mensagem); // valida se é numero, se for letra pede novamente.
        while (entrada <= 0){
            System.out.println("o valor digitado precisa ser positivo. Tente novamente. ");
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
                System.out.println("entrada inválida, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static long longpositivo(Scanner scanner, String mensagem) {
        long valor = lerLong(scanner, mensagem);
        while (valor < 0) {
            System.out.println("o valor nao é valido, precisa ser positivo.");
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
                System.out.println("entrada inválida, digite um número. ");
                scanner.nextLine();
            }
        }
    }
    public static int intPositivo (Scanner scanner, String mensagem){
        int entrada = lerInt(scanner, mensagem);
        while (entrada <= 0){
            System.out.println("o valor digitado precisa ser maior que zero. Tente novamente. ");
            entrada = lerInt(scanner,mensagem);


        } return entrada;
    }
    public static void cadastrarProduto(Scanner scanner, ArrayList <Produto> produtos){
        scanner.useLocale(Locale.US); //scanner vai usar ingles
        System.out.print("digite o nome do produto: ");
        String nomeDigitado = scanner.nextLine();
        double precoDigitado = doublePositivo(scanner, "digite o preço do produto: ex: 12.90 ");
        long quantidadeDigitada = longpositivo(scanner, "digite a quantidade do produto:");
        Produto produto = new Produto(
                nomeDigitado,
                precoDigitado,
                quantidadeDigitada);


        produtos.add(produto);
    }


    public static void main (String[] args){
        ArrayList <Produto> produtos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); //scanner vai usar ingles




        int opcao = 0;


        while (opcao != 7) {
            System.out.println("1 - Cadastrar produtos");
            System.out.println("2 - Adicionar estoque");
            System.out.println("3 - Retirar estoque");
            System.out.println("4 - Mostrar valor em estoque");
            System.out.println("5 - Mostrar a quantidade em estoque");
            System.out.println("6 - Exibir produto ");
            System.out.println("7 - Sair");


            opcao = intPositivo(scanner, "digite a opção desejada: ");


            if (opcao <= 0 || opcao > 7) {
                System.out.println("entrada invalida tente novamente.");
            } else {


                // a variável precisa existir antes do loop
                switch (opcao) {
                    case 1:
                        cadastrarProduto(scanner, produtos);
                        break;
                    case 2:
                        if (produtos.isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                            break;
                        } else {
                            for (int i = 0; i < produtos.size(); i++) {
                                System.out.println(i + " - " + produtos.get(i).getNome());
                            }
                            int indice = 0;
                            indice = lerInt(scanner, "digite o indice do produto que deseja alterar:");
                            if (indice < 0 || indice >= produtos.size()) {
                                System.out.println("Produto inválido.");
                                break;
                            }
                            Produto produtoSelecionado = produtos.get(indice);


                            long quantidadeAdicionar = longpositivo(scanner, "quantos itens voce quer adicionar? ");


                            produtoSelecionado.adicionarEstoque(quantidadeAdicionar);

                            break;
                        }
                    case 3:
                        if (produtos.isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                            break;
                        } else {
                            for (int i = 0; i < produtos.size(); i++) {
                                System.out.println(i + " - " + produtos.get(i).getNome());
                            }
                            int indice = 0;
                            indice = lerInt(scanner, "digite o indice do produto que deseja alterar:");
                            if (indice < 0 || indice >= produtos.size()) {
                                System.out.println("Produto inválido.");
                                break;
                            }
                            Produto produtoSelecionado = produtos.get(indice);
                            System.out.println("Estoque atual do produto: "+ produtoSelecionado.getQtdEstoque());
                            long quantidadeRetirar = longpositivo(scanner, "quantos itens voce quer retirar? ");
                            produtoSelecionado.retirarEstoque(quantidadeRetirar);
                            break;
                        }
                    case 4:
                        if (produtos.isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                            break;
                        } else {
                            for (int i = 0; i < produtos.size(); i++) {
                                System.out.println(i + " - " + produtos.get(i).getNome());
                            }
                            int indice = 0;
                            indice = lerInt(scanner, "digite o indice do produto que deseja alterar:");
                            if (indice < 0 || indice >= produtos.size()) {
                                System.out.println("Produto inválido.");
                                break;
                            }
                            Produto produtoSelecionado = produtos.get(indice);
                            produtoSelecionado.calcularEstoque();
                            break;
                        }

                    case 5:
                        if (produtos.isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                            break;
                        } else {
                            for (int i = 0; i < produtos.size(); i++) {
                                System.out.println(i + " - " + produtos.get(i).getNome());
                            }

                            int indice = 0;
                            indice = lerInt(scanner, "digite o indice do produto que deseja alterar:");
                            if (indice < 0 || indice >= produtos.size()) {
                                System.out.println("Produto inválido.");
                                break;
                            }
                            Produto produtoSelecionado = produtos.get(indice);
                            System.out.println("Quantidade disponível em estoque: " + produtoSelecionado.getQtdEstoque());
                            break;
                        }
                    case 6:
                        if (produtos.isEmpty()) {
                            System.out.println("Não há produtos cadastrados. ");
                            continue;
                        }else {
                            for (Produto produto : produtos) {
                                produto.exibirDados();
                            }
                            break;
                        }
                    case 7:
                        System.out.println("programa encerrado");
                        break;
                    default:
                            System.out.println("opção invalida. ");
                                        }


                                }
                        }


                }
            }
