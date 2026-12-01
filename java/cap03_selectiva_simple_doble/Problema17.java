package cap03_selectiva_simple_doble;

/**
 * Problema 17: Dado un número, devolver el doble si el número no es par; caso contrario, el triple.
 */
import java.util.Scanner;

public class Problema17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int r;
        if (!(n % 2 == 0)) {
            r = n * 2;
        } else {
            r = n * 3;
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
