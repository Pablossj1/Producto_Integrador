package cap03_selectiva_simple_doble;

/**
 * Problema 16: Dados tres números enteros, devolver el número mayor.
 */
import java.util.Scanner;

public class Problema16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        System.out.print("Numero 3: ");
        int n3 = scanner.nextInt();
        int m;
        if (n1 > n2) {
            if (n1 > n3) {
                m = n1;
            } else {
                m = n3;
            }
        } else {
            if (n2 > n3) {
                m = n2;
            } else {
                m = n3;
            }
        }
        System.out.println("\nMayor: " + m);
        scanner.close();
    }
}
