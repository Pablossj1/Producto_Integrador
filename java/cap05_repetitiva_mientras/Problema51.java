package cap05_repetitiva_mientras;

/**
 * Problema 51: Obtenga el cociente y el residuo de una división mediante restas sucesivas (Mientras).
 */
import java.util.Scanner;

public class Problema51 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numerador: ");
        int n = scanner.nextInt();
        System.out.print("Denominador: ");
        int d = scanner.nextInt();
        int c = 0;
        while (n >= d) {
            n -= d;
            c++;
        }
        int r = n;
        System.out.println("\nCociente: " + c);
        System.out.println("Residuo: " + r);
        scanner.close();
    }
}
