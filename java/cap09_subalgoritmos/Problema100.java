package cap09_subalgoritmos;

/**
 * Problema 100: Crear un algoritmo para hallar el factorial de un número. Cree una función para resolver el problema.
 */
import java.util.Scanner;

public class Problema100 {
    public static int factorial(int num) {
        int f = 1;
        for (int i = 1; i <= num; i++) {
            f *= i;
        }
        return f;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int f = factorial(n);
        System.out.println();
        System.out.println("Factorial: " + f);
        scanner.close();
    }
}
