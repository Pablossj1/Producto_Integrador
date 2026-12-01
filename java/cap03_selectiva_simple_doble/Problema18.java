package cap03_selectiva_simple_doble;

/**
 * Problema 18: Dados 3 números, devolver los números en orden ascendente.
 */
import java.util.Scanner;

public class Problema18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = scanner.nextInt();
        System.out.print("Numero 2: ");
        int n2 = scanner.nextInt();
        System.out.print("Numero 3: ");
        int n3 = scanner.nextInt();
        int mayor, menor, inter;
        if (n1 > n2 && n1 > n3) {
            mayor = n1;
        } else {
            if (n2 > n1 && n2 > n3) {
                mayor = n2;
            } else {
                mayor = n3;
            }
        }
        if (n1 < n2 && n1 < n3) {
            menor = n1;
        } else {
            if (n2 < n1 && n2 < n3) {
                menor = n2;
            } else {
                menor = n3;
            }
        }
        inter = (n1 + n2 + n3) - (mayor + menor);
        System.out.println("\nMayor: " + mayor);
        System.out.println("Intermedio: " + inter);
        System.out.println("Menor : " + menor);
        scanner.close();
    }
}
