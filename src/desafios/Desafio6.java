package desafios;

import java.util.Locale;
import java.util.Scanner;

public class Desafio6 {
    static void main(String[] args) {
        String[] jogadores = {"Felipe", "Carlos", "Amanda", "Pedro", "Lucas"};
        int contador = 1;
        for (String jogador : jogadores) {
            System.out.println("Jogador " + contador + ": " + jogador + " está participando do jogo.");
            contador++;

        }
        System.out.println("----JOGADORES CADASTRADOS----");
        for (String jogador : jogadores) {
            System.out.println(jogador);
            System.out.println("O número de caracteres que o jogador tem: " + jogador.length());
            System.out.println("O nome do jogador em maiúsculo: " + jogador.toUpperCase(Locale.ROOT));
            boolean possuiLetra = jogador.contains("a");
            if (possuiLetra){
                System.out.println("Sim");
            } else
                System.out.println("Não");

            System.out.println("Jogador possui letra a em seu nome? " + possuiLetra);
        }
        Scanner procurarnome = new Scanner(System.in);
        System.out.println("Digite um nome para pesquisar: " + procurarnome);
        String nomePesquisa = procurarnome.nextLine();

        boolean encontrado = false;
        for (String jogador : jogadores) {
            if (jogador.equals(nomePesquisa))
            { encontrado = true;
            }
        }
        if (encontrado) {
            System.out.println("Nome encontrado!");
        } else
            System.out.println("Nome não encontrado!");
        }
        }

