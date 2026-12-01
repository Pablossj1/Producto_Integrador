package cap09_subalgoritmos;

/**
 * Propuesto 78: Invertir un número entero usando una función
 */
import java.util.Scanner;

public class Propuesto78 {
    public static int invertirNumero(int numero) {
        int signo = numero < 0 ? -1 : 1;
        int n = Math.abs(numero);
        int invertido = 0;
        while (n > 0) {
            invertido = invertido * 10 + (n % 10);
            n /= 10;
        }
        return signo * invertido;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        int numero = sc.nextInt();
        System.out.println("Número invertido: " + invertirNumero(numero));
        sc.close();
    }
}
