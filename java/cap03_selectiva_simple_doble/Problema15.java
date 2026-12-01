package cap03_selectiva_simple_doble;

/**
 * Problema 15: Determinar si un número entero es par o impar.
 */
import java.util.Scanner;

public class Problema15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        String r;
        if (n % 2 == 0) {
            r = "PAR";
        } else {
            r = "IMPAR";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
