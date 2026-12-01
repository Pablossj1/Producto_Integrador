package cap03_selectiva_simple_doble;

/**
 * Problema 23: Elabore un algoritmo que resuelva una ecuación de primer grado: ax + b = 0.
 */
import java.util.Scanner;

public class Problema23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("a: ");
        float a = scanner.nextFloat();
        System.out.print("b: ");
        float b = scanner.nextFloat();
        float x;
        if (a != 0) {
            x = -b / a;
        } else {
            x = 0;
        }
        System.out.println("\nx: " + x);
        scanner.close();
    }
}
