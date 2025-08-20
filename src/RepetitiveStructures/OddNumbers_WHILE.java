package RepetitiveStructures;

public class OddNumbers_WHILE {
    public static void main(String[] args) {

        System.out.println("=== Gerador de Números Ímpares ===");
        System.out.println("Números Ímpares de 1 até 50.");
        int max = 50;
        int i = 1;

        while (i <= max) {
            System.out.println(i);
            i += 2;
        }

        System.out.println("=== Fim do Programa ===");
    }
}
