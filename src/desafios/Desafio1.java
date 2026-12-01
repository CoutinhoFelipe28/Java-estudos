package desafios;

public class Desafio1 {
    public static void main(String[] args) {
        System.out.println("Sistema de notas");

        double nota1 = 8;
        double nota2 = 7;
        double nota3 = 5;
        double notatotal = (nota1 + nota2 + nota3) / 3;

        if (notatotal >= 7) {
            System.out.println("Parabéns, você foi aprovado!");
        } else if (notatotal >= 5 && notatotal < 7) {
            System.out.println("Você está em recuperação!");
        }else {
            System.out.println("Você foi reprovado!");
        }
    }
}
