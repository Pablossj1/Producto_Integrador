package cap04_selectiva_multiple;

/**
 * Problema 28: Dados dos números enteros y un operador (+, -, * y /), devolver la operación de los dos números.
 */
import java.util.Scanner;

public class Problema28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Operacion: ");
        char op = scanner.next().charAt(0);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int r = 0;
        if (op == '+') {
            r = n1 + n2;
        } else if (op == '-') {
            r = n1 - n2;
        } else if (op == '*') {
            r = n1 * n2;
        } else if (op == '/') {
            if (n2 != 0) {
                r = n1 / n2;
            } else {
                r = 0;
            }
        }
        System.out.println("\nResultado: " + r);
        scanner.close();
    }
}
