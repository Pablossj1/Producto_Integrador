package cap09_subalgoritmos;

/**
 * Problema 99: Dado un número, determinar cuántos dígitos tiene. Cree una función para resolver el problema.
 */
import java.util.Scanner;

public class Problema99 {
    public static int cantidadDigitos(int num) {
        int c = 0;
        while (num > 0) {
            num = num / 10;
            c += 1;
        }
        return c;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        int c = cantidadDigitos(n);
        System.out.println();
        System.out.println("Cant. Digitos: " + c);
        scanner.close();
    }
}
