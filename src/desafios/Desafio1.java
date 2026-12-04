package desafios;
import java.util.Scanner;

public class Desafio1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Sistema de notas");
        System.out.println("Qual é o seu nome?");
        String name = scanner.nextLine();
        System.out.println("Qual foi a sua nota no 1º Bimestre?");
        double nota1 = scanner.nextDouble();
        System.out.println("Qual foi a sua nota no 2º Bimestre?");
        double nota2 = scanner.nextDouble();
        System.out.println("Qual foi a sua nota no 3º Bimestre?");
        double nota3 = scanner.nextDouble();
        double notamedia = (nota1 + nota2 + nota3)/3;
        if (notamedia >= 7) {
            System.out.println("Parabéns, " + name + ". Você foi aprovado!");
        } else if (notamedia >= 5 && notamedia < 7) {
            System.out.println("Você está em recuperação!");
        }else {
            System.out.println("Você foi reprovado!");
        }
    }
}
