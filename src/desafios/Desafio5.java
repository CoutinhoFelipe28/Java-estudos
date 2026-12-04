package desafios;

public class Desafio5 {
    static void main(String[] args){
        String [] players = {"Felipe", "Rafael", "Miguel", "Roberto", "Gustavo"};
        int contador = 1;
        for (String player: players){
            System.out.println("Jogador " + contador +": "  + player + " está participando do jogo.");
            contador++;
        }

    }
}
