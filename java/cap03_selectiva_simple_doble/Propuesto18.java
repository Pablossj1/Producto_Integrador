package cap03_selectiva_simple_doble;

/**
 * Propuesto 18: Comparar dos números enteros a y b
 */
import java.util.Scanner;

public class Propuesto18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero (a): ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número entero (b): ");
        int b = sc.nextInt();
        if (a > b) {
            System.out.println("a es mayor que b");
        } else if (b > a) {
            System.out.println("b es mayor que a");
        } else {
            System.out.println("a es igual a b");
        }
        sc.close();
    }
}
