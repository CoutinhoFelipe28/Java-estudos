package fundamentos.calculadora;

public class Main{
    static void main(String[] args){
        Calculadora calculadora = new Calculadora();
        int resultadoSoma = calculadora.somar(5,10);
        System.out.println(resultadoSoma);
        int resultadoSubtracao = calculadora.subtrair(5,10);
        System.out.println(resultadoSubtracao);
    }

}