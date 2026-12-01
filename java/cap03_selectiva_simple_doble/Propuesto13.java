package cap03_selectiva_simple_doble;

/**
 * Propuesto 13: Determinar si dos números son iguales o diferentes
 */
import java.util.Scanner;

public class Propuesto13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double b = sc.nextDouble();
        if (a == b) {
            System.out.println("Los números son iguales.");
        } else {
            System.out.println("Los números son diferentes.");
        }
        sc.close();
    }
}
