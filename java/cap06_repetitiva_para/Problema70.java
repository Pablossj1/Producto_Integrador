package cap06_repetitiva_para;

/**
 * Problema 70: Dado un número y un divisor, determine cuál es el número múltiplo antecesor al número ingresado.
 */
import java.util.Scanner;

public class Problema70 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        System.out.print("Divisor: ");
        int d = scanner.nextInt();
        int r = 0;
        for (int i = n - 1; i >= 1; i--) {
            if (i % d == 0) {
                r = i;
                break;
            }
        }
        System.out.println("\nRespuesta: " + r);
        scanner.close();
    }
}
