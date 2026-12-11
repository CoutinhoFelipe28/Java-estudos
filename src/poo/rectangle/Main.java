package poo.rectangle;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Retangulo r = new Retangulo();


        System.out.println("Enter rectangle width and height: ");
        r.height = sc.nextDouble();
        r.width = sc.nextDouble();
        System.out.println("AREA = " + r.areaRetangulo());
        System.out.println("PERIMETER = " + r.perimeter());
        System.out.println("DIAGONAL = " + r.diagonal());

    }
}
