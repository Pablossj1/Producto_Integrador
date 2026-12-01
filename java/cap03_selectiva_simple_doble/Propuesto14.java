package cap03_selectiva_simple_doble;

/**
 * Propuesto 14: Doble si es positivo, triple si es negativo y cero si es neutro
 */
import java.util.Scanner;

public class Propuesto14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int n = sc.nextInt();
        int resultado;
        if (n > 0) {
            resultado = n * 2;
        } else if (n < 0) {
            resultado = n * 3;
        } else {
            resultado = 0;
        }
        System.out.println("Resultado: " + resultado);
        sc.close();
    }
}
