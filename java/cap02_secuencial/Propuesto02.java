package cap02_secuencial;

/**
 * Propuesto 2: Cantidad de números enteros incluidos entre dos enteros
 */
import java.util.Scanner;

public class Propuesto02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero (a): ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número entero (b): ");
        int b = sc.nextInt();
        int cantidad = (a != b) ? Math.abs(b - a) - 1 : 0;
        System.out.println("Cantidad de números enteros incluidos entre " + a + " y " + b + ": " + cantidad);
        sc.close();
    }
}
