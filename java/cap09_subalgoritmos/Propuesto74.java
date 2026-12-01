package cap09_subalgoritmos;

/**
 * Propuesto 74: Suma de dígitos pares e impares de un número usando un procedimiento
 */
import java.util.Scanner;

public class Propuesto74 {
    public static void sumarDigitos(int numero, int[] salida) {
        int n = Math.abs(numero);
        int pares = 0;
        int impares = 0;
        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) {
                pares += d;
            } else {
                impares += d;
            }
            n /= 10;
        }
        salida[0] = pares;
        salida[1] = impares;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();
        int[] salida = new int[2];
        sumarDigitos(numero, salida);
        System.out.println("Suma de dígitos pares: " + salida[0]);
        System.out.println("Suma de dígitos impares: " + salida[1]);
        sc.close();
    }
}
