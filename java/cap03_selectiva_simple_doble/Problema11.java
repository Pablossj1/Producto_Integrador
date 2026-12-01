package cap03_selectiva_simple_doble;

/**
 * Problema 11: Dados dos números enteros diferentes, devolver el número mayor.
 */
import java.util.Scanner;

public class Problema11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int m = 0;
        if (n1 > n2) {
            m = n1;
        }
        if (n2 > n1) {
            m = n2;
        }
        System.out.println("\nMayor: " + m);
        scanner.close();
    }
}
