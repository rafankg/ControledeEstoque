package ControledeEstoque;
import java.util.Locale;
import java.util.Scanner;




public class Produto {
    private String nome;
    private  double preco;
    private long qtdEstoque;
    private final int id;
    private static int proximoId = 1;










    public Produto(String nome, double preco, long qtdEstoque){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome do produto não pode ser vazio. ");
        }


        if (preco < 0) {
            throw new IllegalArgumentException("O preço precisa ser maior que zero. ");
        }




        if (qtdEstoque < 0) {
            throw new IllegalArgumentException("A quantidade precisa ser maior ou igual a zero.");
        }
        this.id = proximoId;
        proximoId++;
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
    }








    public void exibirDados(){
        System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "ID: %d| Produto: %s | Preço: R$ %.2f | Quantidade: %d unidades.%n", id,
                nome, preco, qtdEstoque
        );
    }
    public void adicionarEstoque(long qtdAdicionada){
        if (qtdAdicionada > 0) {
            qtdEstoque = qtdAdicionada + qtdEstoque;
            System.out.println("quantidade do estoque atualizada: " + qtdEstoque);
        } else {
            System.out.println("A quantidade precisa ser maior que zero.");
        }
    }


    public void retirarEstoque(long qtdRetirada){
        if (qtdRetirada <= 0){
            System.out.println("A retirada precisa ser maior que zero. ");
        } else if (qtdRetirada > qtdEstoque) {
            System.out.println("Estoque insuficiente. Disponível: " + qtdEstoque + "unidades.");
        } else {
            qtdEstoque = qtdEstoque - qtdRetirada;
            System.out.println("valor atualizado: " + qtdEstoque);
        }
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
    public int getId(){
        return  this.id;
    }








}
