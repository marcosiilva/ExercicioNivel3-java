package RepetitiveStructures;

import java.util.Scanner;

public class Countdown_DOWHILE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Contagem regressiva ===");
        System.out.print("Digite o número inicial da contagem: ");
        int start = sc.nextInt();
        do {
            System.out.println(start);
            start--;
        } while (start >= 0);

        System.out.println("=== Fim da contagem! ===");

        sc.close();
    }
}
