package cap05_repetitiva_mientras;

/**
 * Propuesto 35: Se requiere saber si existe un determinado dígito en un número dado.
 */
import java.util.Scanner;

public class Propuesto35 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero entero: ");
        long n = scanner.nextLong();
        System.out.print("Digito a buscar (0-9): ");
        int d = scanner.nextInt();

        long temp = Math.abs(n);
        boolean existe = false;
        if (temp == 0) {
            existe = (d == 0);
        } else {
            while (temp > 0 && !existe) {
                if (temp % 10 == d) {
                    existe = true;
                }
                temp /= 10;
            }
        }

        if (existe) {
            System.out.println("\nEl digito " + d + " SI existe en el numero " + n + ".");
        } else {
            System.out.println("\nEl digito " + d + " NO existe en el numero " + n + ".");
        }
        scanner.close();
    }
}
