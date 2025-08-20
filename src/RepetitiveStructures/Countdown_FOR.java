package RepetitiveStructures;

import java.util.Scanner;

public class Countdown_FOR {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Contagem regressiva ===");
        System.out.print("Digite o número inicial da contagem: ");
        int start = sc.nextInt();
        for(int i = start;  i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("=== Fim da contagem! ===");

        sc.close();
    }
}
