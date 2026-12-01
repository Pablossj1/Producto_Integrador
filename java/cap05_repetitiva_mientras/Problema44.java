package cap05_repetitiva_mientras;

/**
 * Problema 44: Obtener la cantidad de los primeros N números múltiplos de 5 (Mientras).
 */
import java.util.Scanner;

public class Problema44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = 0, i = 1;
        while (i <= n) {
            if (i % 5 == 0) {
                c += 1;
            }
            i++;
        }
        System.out.println("\nCantidad: " + c);
        scanner.close();
    }
}
