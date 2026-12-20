package ControledeEstoque;
import java.util.List;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;


public class Estoque {
    private ArrayList <Produto> produtos = new ArrayList<>();


    public void cadastrarProduto(Produto produto){
        produtos.add(produto);


    }
    public List<Produto> listarProdutos() {
        return List.copyOf(produtos);
    }


    public Produto buscarId(int id){
        for (Produto produto : produtos){
            if (produto.getId() == id){
                return produto;
            }
        }
        return null;
    }


    public void removerProduto(Produto produtoSelecionado){
        produtos.remove(produtoSelecionado);
    }


    // Calcula o valor total de TODO o estoque
    public double calcularEstoqueTodo() {
        double valorTotal = 0;
        for (Produto produto : produtos) {
            valorTotal += produto.getQtdEstoque() * produto.getPreco();
        }
        return valorTotal;
    }
    public double calcularEstoque(Produto produtoSelecionado){
        return produtoSelecionado.getQtdEstoque() * produtoSelecionado.getPreco();
    }


}
