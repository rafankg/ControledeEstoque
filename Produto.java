package ControledeEstoque;




import java.util.Scanner;




public class Produto {
    private String nome;
    private  double preco;
    private long qtdEstoque;








    public Produto(String nome, double preco, long qtdEstoque){
        if (preco < 0) {
            throw new IllegalArgumentException("Preço inválido!");
        }




        if (qtdEstoque < 0) {
            throw new IllegalArgumentException("Quantidade inválida!");
        }
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
    }








    public void exibirDados(){
        System.out.println("Nome do produto: "+ nome + " | "+ "valor do produto: R$ " + preco + " | "+ "Quantidade em estoque: "+ qtdEstoque);
    }
    public void adicionarEstoque(long qtdAdicionada){
        if (qtdAdicionada > 0) {
            qtdEstoque = qtdAdicionada + qtdEstoque;
            System.out.println("quantidade do estoque atualizada: " + qtdEstoque);
        } else {
            System.out.println("a quantidade precisa ser maior que zero.");
        }
    }








    public void retirarEstoque(long qtdRetirada){
        if (qtdRetirada > 0 &&  qtdRetirada <= qtdEstoque){
            qtdEstoque = qtdEstoque - qtdRetirada;
            System.out.println("valor atualizado: " + qtdEstoque);
        }else {
            System.out.println("a retirada nao pode ser realizada.");
        }
    }
    public void calcularEstoque(){
        double valorEstoque = qtdEstoque*preco;
        System.out.println("O valor montante no estoque é de R$ " + valorEstoque);
    }




    public long getQtdEstoque(){
        return this.qtdEstoque;
    }
    public String getNome(){
        return this.nome;
    }
    public double getPreco(){
        return this.preco;
    }








}
