package poo.produtos;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Produto produto = new Produto();
        System.out.println("Coloque as informações do produto: ");
        System.out.print("Nome: ");
        produto.name = sc.nextLine();
        System.out.print("Preço: R$");
        produto.price = sc.nextDouble();
        System.out.print("Quantidade em estoque: ");
        produto.quantity = sc.nextInt();

        System.out.println("Informações do produto:" + produto);
        System.out.println("Adicione mais produtos do estoque: ");
        int quantityAdd = sc.nextInt();
        produto.addProducts(quantityAdd);
        System.out.println("Informações atualizadas do produto:" + produto);
        System.out.println("Remova alguns produtos do estoque: ");
        int quantityRemove = sc.nextInt();
        produto.removeProducts(quantityRemove);
        System.out.println("Informações atualizadas do produto: " + produto);

        sc.close();
    }
}
