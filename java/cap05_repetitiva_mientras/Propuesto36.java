package cap05_repetitiva_mientras;

/**
 * Propuesto 36: Dado un número entero, determinar cuál es el porcentaje de dígitos pares, impares y neutros (0).
 */
import java.util.Scanner;

public class Propuesto36 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero entero: ");
        long n = scanner.nextLong();
        long temp = Math.abs(n);
        int pares = 0, impares = 0, neutros = 0;

        if (temp == 0) {
            neutros = 1;
        } else {
            while (temp > 0) {
                int dig = (int) (temp % 10);
                if (dig == 0) neutros++;
                else if (dig % 2 == 0) pares++;
                else impares++;
                temp /= 10;
            }
        }

        int total = pares + impares + neutros;
        System.out.printf("\nPorcentaje de digitos pares: %.2f%%%n", pares * 100.0 / total);
        System.out.printf("Porcentaje de digitos impares: %.2f%%%n", impares * 100.0 / total);
        System.out.printf("Porcentaje de digitos neutros (0): %.2f%%%n", neutros * 100.0 / total);
        scanner.close();
    }
}
