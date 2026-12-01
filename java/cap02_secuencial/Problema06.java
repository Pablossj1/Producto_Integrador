package cap02_secuencial;

/**
 * Problema 6: Dado un número de 5 dígitos, devolver el número en orden inverso.
 */
import java.util.Scanner;

public class Problema06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int r = n % 10;
        n = n / 10;
        int ni = r * 10;

        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;

        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;

        r = n % 10;
        n = n / 10;
        ni = (ni + r) * 10;

        ni = ni + n;
        System.out.println("\nInverso: " + ni);
        scanner.close();
    }
}
