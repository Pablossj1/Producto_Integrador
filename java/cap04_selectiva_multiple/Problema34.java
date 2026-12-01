package cap04_selectiva_multiple;

/**
 * Problema 34: Importe de examen de admisión según colegio (N/P) y nivel (A/B/C).
 */
import java.util.Scanner;

public class Problema34 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Colegio: ");
        char c = scanner.next().toUpperCase().charAt(0);
        System.out.print("Nivel: ");
        char n = scanner.next().toUpperCase().charAt(0);
        int mp = 0;
        if (c == 'N') {
            if (n == 'A') mp = 300;
            else if (n == 'B') mp = 200;
            else if (n == 'C') mp = 100;
        } else if (c == 'P') {
            if (n == 'A') mp = 400;
            else if (n == 'B') mp = 300;
            else if (n == 'C') mp = 200;
        }
        System.out.println("\nMonto a pagar: " + mp);
        scanner.close();
    }
}
