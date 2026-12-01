package cap08_cadenas;

/**
 * Propuesto 67: Contar cuántas palabras palíndromos hay en una frase
 */
import java.util.Scanner;

public class Propuesto67 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine().trim();
        int contador = 0;

        if (!frase.isEmpty()) {
            String[] palabras = frase.split("\\s+");
            for (String p : palabras) {
                String limpia = p.toLowerCase();
                String inv = new StringBuilder(limpia).reverse().toString();
                if (limpia.equals(inv)) {
                    contador++;
                }
            }
        }

        System.out.println("Cantidad de palabras palíndromos: " + contador);
        sc.close();
    }
}
