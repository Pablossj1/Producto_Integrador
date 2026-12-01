package cap05_repetitiva_mientras;

/**
 * Propuesto 40: Dados 2 números, obtener el MCD (máximo común divisor) usando el método de factorización simultánea.
 */
import java.util.Scanner;

public class Propuesto40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Primer numero: ");
        int a = scanner.nextInt();
        System.out.print("Segundo numero: ");
        int b = scanner.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);
        int mcd;

        if (x == 0) {
            mcd = y;
        } else if (y == 0) {
            mcd = x;
        } else {
            mcd = 1;
            int d = 2;
            while (d <= x && d <= y) {
                if (x % d == 0 && y % d == 0) {
                    mcd *= d;
                    x /= d;
                    y /= d;
                } else {
                    d++;
                }
            }
        }

        System.out.println("\nMCD (Factorizacion simultanea): " + mcd);
        scanner.close();
    }
}
