package cap09_subalgoritmos;

/**
 * Problema 98: Determinar si un número entero es par o impar. Cree un procedimiento para resolver el problema.
 */
import java.util.Scanner;

public class Problema98 {
    public static void parImpar(int num, StringBuilder res) {
        if (num % 2 == 0) {
            res.append("PAR");
        } else {
            res.append("IMPAR");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = scanner.nextInt();
        StringBuilder r = new StringBuilder();
        parImpar(n, r);
        System.out.println();
        System.out.println("Resultado: " + r.toString());
        scanner.close();
    }
}
