package desafios;

import java.util.Scanner;

public class Desafio4 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual operador você quer utilizar? + - * /");
        System.out.println("Digite 1 para somar");
        System.out.println("Digite 2 para subtrair");
        System.out.println("Digite 3 para multiplicar");
        System.out.println("Digite 4 para dividir");
        int option = scanner.nextInt();
        System.out.println("Escolha um número: ");
        double num1 = scanner.nextDouble();
        System.out.println("Escolha outro número");
        double num2 = scanner.nextDouble();
        double resultado = 0;
        switch (option){
            case 1 -> resultado = num1 + num2;
            case 2 -> resultado = num1 - num2;
            case 3 -> resultado = num1 * num2;
            case 4 -> resultado = num1 / num2;
            default -> System.out.println("Opção inválida!");
        }
        System.out.println("Resultado:" + resultado);
    }
}
