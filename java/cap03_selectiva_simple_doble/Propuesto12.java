package cap03_selectiva_simple_doble;

/**
 * Propuesto 12: Devolver el número menor de dos números enteros
 */
import java.util.Scanner;

public class Propuesto12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int b = sc.nextInt();
        int menor = (a < b) ? a : b;
        System.out.println("El número menor es: " + menor);
        sc.close();
    }
}
