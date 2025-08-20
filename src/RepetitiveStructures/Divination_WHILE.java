package RepetitiveStructures;

import java.util.Scanner;

public class Divination_WHILE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Jogo de Adivinhação ====");
        int drawnNumber = (int)(Math.random() * 100) + 1;
        int kick = 0;
        int attempts = 0;

        while (kick != drawnNumber) {
            System.out.print("Tente adivinhar o número: ");
            kick = sc.nextInt();
            attempts++;

            if (kick < drawnNumber) {
                System.out.println("Erro! O número é maior.");
            }

            else if (kick > drawnNumber) {
                System.out.println("Erro! O número é menor.");
            }

            else {
                System.out.println("Parabéns! Você acertou em " + attempts + " tentativas.");
            }
        }
            sc.close();

        System.out.println("=== Fim do Programa ===");
    }
}
