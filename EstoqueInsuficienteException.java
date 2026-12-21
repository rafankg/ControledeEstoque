package ControledeEstoque;

public class EstoqueInsuficienteException extends RuntimeException{
    public EstoqueInsuficienteException(long disponivel, long solicitado){
        super("Estoque insuficiente. Disponível: " + disponivel + " unidades, solicitado: " + solicitado);
    }
}
