import Entidade.Camiseta;
import Entidade.Estampada;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantas camisetas você deseja cadastrar? : ");
        int qtd = sc.nextInt();

        for(int i = 0; i < qtd; i++){
            System.out.println("\n--- Cadastro #" + (i + 1) + " ---");

            System.out.print("Digite a cor da camiseta: ");
            String cor = sc.next();

            System.out.print("Digite o tamanho da camiseta: ");
            String tamanho = sc.next();

            System.out.print("Digite o preço original: ");
            double preco = sc.nextDouble();

            System.out.print("É uma camiseta estampada? (s/n): ");
            String ch = sc.next();

            Camiseta camiseta;

            if (ch.equalsIgnoreCase("s")) {

                camiseta = new Estampada(cor, tamanho, preco);
            }
            else {

                camiseta = new Camiseta(cor, tamanho, preco);
            }

            System.out.println("------------------------------");
            System.out.println("Resumo do Pedido:");
            System.out.println("Tipo: " + (camiseta instanceof Estampada ? "Estampada" : "Simples"));
            System.out.println("Cor: " + camiseta.getCor());
            System.out.printf("Preço Original: R$ %.2f%n", camiseta.getPreco());
            System.out.printf("Preço com Desconto: R$ %.2f%n", camiseta.calcularDesconto());
        }

        sc.close();
    }


    // a) Por que o uso de herança foi importante neste projeto?
    // Sem ele não seria possivel pegar alguns dados. Pois existem dados privados no codigo

    // Como o polimorfismo foi aplicado e como isso torna o sistema mais flexível?
    // Desta forma o código fica menor, não necessitando muitas vezes e sim apenas uma vez
}