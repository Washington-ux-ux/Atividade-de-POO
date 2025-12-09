package Entidade;

public class Estampada extends Camiseta {

    public Estampada(String cor, String tamanho, double preco){
        super(cor, tamanho, preco);
    }

    @Override
    public double calcularDesconto() {
        return getPreco() - (getPreco() * 0.05);
    }
}