package cap02_secuencial;

/**
 * Propuesto 1: Suma y resta de dos números enteros
 */
import java.util.Scanner;

public class Propuesto01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero (a): ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número entero (b): ");
        int b = sc.nextInt();
        int suma = a + b;
        int resta = a - b;
        System.out.println("a + b = " + suma);
        System.out.println("a - b = " + resta);
        sc.close();
    }
}
