package cap05_repetitiva_mientras;

/**
 * Problema 41: Obtener la suma de los primeros N números naturales positivos (Mientras).
 */
import java.util.Scanner;

public class Problema41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int i = 1, s = 0;
        while (i <= n) {
            s += i;
            i += 1;
        }
        System.out.println("\nSuma: " + s);
        scanner.close();
    }
}
