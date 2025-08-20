package RepetitiveStructures;

import java.util.Scanner;

public class MultiplicationTable_WHILE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Gerador de Tabuada (WHILE) ===");
        System.out.print("Digite um valor para iniciar o programa: ");
        int numero = sc.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        System.out.println("=== Fim do Programa ===");

        sc.close();
    }
}