package cap06_repetitiva_para;

/**
 * Propuesto 43: Dado un rango numérico entero positivo a y b, obtener la suma y la cantidad de los números pares, impares y múltiplos de 3.
 */
import java.util.Scanner;

public class Propuesto43 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese inicio del rango (a): ");
        int a = scanner.nextInt();
        System.out.print("Ingrese fin del rango (b): ");
        int b = scanner.nextInt();
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }
        long sumaPares = 0, sumaImpares = 0, sumaMult3 = 0;
        int cantPares = 0, cantImpares = 0, cantMult3 = 0;
        for (int i = a; i <= b; i++) {
            if (i % 2 == 0) {
                sumaPares += i;
                cantPares++;
            } else {
                sumaImpares += i;
                cantImpares++;
            }
            if (i % 3 == 0) {
                sumaMult3 += i;
                cantMult3++;
            }
        }
        System.out.println("\nPares       -> Cantidad: " + cantPares + ", Suma: " + sumaPares);
        System.out.println("Impares     -> Cantidad: " + cantImpares + ", Suma: " + sumaImpares);
        System.out.println("Multiplos 3 -> Cantidad: " + cantMult3 + ", Suma: " + sumaMult3);
        scanner.close();
    }
}
