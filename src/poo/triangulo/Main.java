package poo.triangulo;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Triangulo x, y;
        x = new Triangulo();
        y = new Triangulo();

        System.out.println("Envie as medidas do triângulo X: ");
        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();

        System.out.println("Agora envie as medidas do triângulo Y: ");
        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areaX = x.area();
        double areaY = y.area();

        System.out.printf("A área do triângulo X foi de: %.4f%n", areaX);
        System.out.printf("A área do triângulo Y foi de: %.4f%n", areaY);

        if (areaX > areaY){
            System.out.println("A maior área é X");
        } else{
            System.out.println("A maior área é Y");
        }
    sc.close();
    }
}
