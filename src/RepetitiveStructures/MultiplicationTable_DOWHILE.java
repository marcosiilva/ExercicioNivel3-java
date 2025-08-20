package RepetitiveStructures;

import java.util.Scanner;

public class MultiplicationTable_DOWHILE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Gerador de Tabuada (DO WHILE) ===");
        System.out.print("Digite um valor para iniciar o programa: ");
        int numero = sc.nextInt();

        int i = 1;
        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);

        System.out.println("=== Fim do Programa ===");

        sc.close();
    }
}
