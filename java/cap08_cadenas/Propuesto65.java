package cap08_cadenas;

/**
 * Propuesto 65: Determinar si una palabra existe en una frase
 */
import java.util.Scanner;

public class Propuesto65 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();
        System.out.print("Ingrese la palabra a buscar: ");
        String palabra = sc.nextLine().trim();

        String[] palabras = frase.trim().split("\\s+");
        boolean existe = false;
        for (String p : palabras) {
            if (p.equalsIgnoreCase(palabra)) {
                existe = true;
                break;
            }
        }

        if (existe) {
            System.out.println("La palabra '" + palabra + "' SÍ existe en la frase.");
        } else {
            System.out.println("La palabra '" + palabra + "' NO existe en la frase.");
        }
        sc.close();
    }
}
