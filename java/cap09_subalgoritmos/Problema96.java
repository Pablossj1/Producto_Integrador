package cap09_subalgoritmos;

/**
 * Problema 96: Dados dos números enteros, hallar la suma. Cree una función para resolver el problema.
 */
import java.util.Scanner;

public class Problema96 {
    public static int sumar(int num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        int s = sumar(n1, n2);
        System.out.println();
        System.out.println("Suma: " + s);
        scanner.close();
    }
}
