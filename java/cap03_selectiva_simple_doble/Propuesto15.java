package cap03_selectiva_simple_doble;

/**
 * Propuesto 15: Ordenar tres números enteros en forma ascendente y descendente
 */
import java.util.Scanner;

public class Propuesto15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número entero: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el segundo número entero: ");
        int b = sc.nextInt();
        System.out.print("Ingrese el tercer número entero: ");
        int c = sc.nextInt();
        int temp;
        if (a > b) { temp = a; a = b; b = temp; }
        if (a > c) { temp = a; a = c; c = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        System.out.println("Ascendente: " + a + ", " + b + ", " + c);
        System.out.println("Descendente: " + c + ", " + b + ", " + a);
        sc.close();
    }
}
