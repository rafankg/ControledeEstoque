package ControledeEstoque;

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
        double entrada = lerDouble(scanner, mensagem);
        while (entrada <= 0){
            System.out.println("o valor digitado precisa ser maior que zero. Tente novamente. ");
            entrada = lerDouble(scanner,mensagem);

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
            while (valor <= 0) {
                System.out.println("o valor nao é valido, precisa ser maior que zero.");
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
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); //scanner vao usar ingles.
        System.out.print("digite o nome do produto: ");
        String nomeDigitado = scanner.nextLine();
        double precoDigitado = doublePositivo(scanner, "digite o preço do produto: ex: 12.90 ");
        long quantidadeDigitada = longpositivo(scanner, "digite a quantidade do produto:");


        Produto produto = new Produto(
                nomeDigitado,
                precoDigitado,
                quantidadeDigitada);

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("1 - Exibir produto");
            System.out.println("2 - Adicionar estoque");
            System.out.println("3 - Retirar estoque");
            System.out.println("4 - Mostrar valor em estoque");
            System.out.println("5 - Sair");

            opcao = intPositivo(scanner, "digite a opção desejada: ");

            // a variável precisa existir antes do loop


            switch (opcao) {
                case 1:
                    produto.exibirDados();
                    break;
                case 2:
                    long quantidadeAdicionar = longpositivo(scanner, "quantos itens voce quer adicionar? ");
                    produto.adicionarEstoque(quantidadeAdicionar);
                    break;
                case 3:
                    long quantidadeRetirar = longpositivo(scanner, "quantos itens voce quer retirar? ");
                    produto.retirarEstoque(quantidadeRetirar);
                    break;
                case 4:
                    produto.calcularEstoque();
                    break;
                case 5:
                    System.out.println("programa encerrado");
                    break;


                default:
                    System.out.println("opção invalida. ");


            }
        }
    }
}

