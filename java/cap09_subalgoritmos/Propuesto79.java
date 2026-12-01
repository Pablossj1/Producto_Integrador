package cap09_subalgoritmos;

/**
 * Propuesto 79: Determinar si una palabra es palíndromo usando una función
 */
import java.util.Scanner;

public class Propuesto79 {
    public static boolean esPalindromo(String palabra) {
        String limpia = palabra.trim().toLowerCase();
        String invertida = new StringBuilder(limpia).reverse().toString();
        return !limpia.isEmpty() && limpia.equals(invertida);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine().trim();
        if (esPalindromo(palabra)) {
            System.out.println("La palabra '" + palabra + "' ES palíndromo.");
        } else {
            System.out.println("La palabra '" + palabra + "' NO es palíndromo.");
        }
        sc.close();
    }
}
