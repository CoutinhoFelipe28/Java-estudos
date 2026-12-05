package fundamentos.retangulo;



public class Main{
    static void main(String[] args){
        Retangulo r1 = new Retangulo();
        r1.largura = 8;
        r1.altura = 10;
        double resultado = r1.calcularArea();
        System.out.println(resultado);

        Retangulo r2 = new Retangulo();
        r2.largura = 10;
        r2.altura = 4;
        double resultado2 = r2.calcularArea();
        System.out.println(resultado2);
    }
}