package RepetitiveStructures;

import java.util.Scanner;

public class MultiplicationTable_FOR {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Gerador de Tabuada ===");
        System.out.print("Digite um valor para iniciar o programa: ");
        int numero = sc.nextInt();

        System.out.println("Tabuada do " + numero);
        for(int i = 0; i <= 10; i++){
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        System.out.println("===Fim do Programa ===");

        sc.close();
    }
}
