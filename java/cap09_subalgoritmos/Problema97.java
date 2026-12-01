package cap09_subalgoritmos;

/**
 * Problema 97: Dados dos números enteros diferentes, devolver el número mayor. Cree una función para resolver el problema.
 */
import java.util.Scanner;

public class Problema97 {
    public static int mayor(int n1, int n2) {
        int m = 0;
        if (n1 > n2) {
            m = n1;
        }
        if (n2 > n1) {
            m = n2;
        }
        return m;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int m = mayor(n1, n2);
        System.out.println();
        System.out.println("Mayor: " + m);
        scanner.close();
    }
}
