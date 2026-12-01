package cap08_cadenas;

/**
 * Propuesto 66: Determinar si una palabra es palíndromo
 */
import java.util.Scanner;

public class Propuesto66 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String palabra = sc.nextLine().trim();
        String limpia = palabra.toLowerCase();
        String invertida = new StringBuilder(limpia).reverse().toString();

        if (!limpia.isEmpty() && limpia.equals(invertida)) {
            System.out.println("La palabra '" + palabra + "' ES palíndromo.");
        } else {
            System.out.println("La palabra '" + palabra + "' NO es palíndromo.");
        }
        sc.close();
    }
}
