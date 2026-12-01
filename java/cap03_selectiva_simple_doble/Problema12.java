package cap03_selectiva_simple_doble;

/**
 * Problema 12: Determinar si un número entero es positivo, negativo o neutro.
 */
import java.util.Scanner;

public class Problema12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        String r;
        if (n > 0) {
            r = "POSITIVO";
        } else if (n < 0) {
            r = "NEGATIVO";
        } else {
            r = "NEUTRO";
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
