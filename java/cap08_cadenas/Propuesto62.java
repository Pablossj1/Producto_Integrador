package cap08_cadenas;

/**
 * Propuesto 62: Invertir un nombre
 */
import java.util.Scanner;

public class Propuesto62 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un nombre: ");
        String nombre = sc.nextLine();
        String invertido = new StringBuilder(nombre).reverse().toString();
        System.out.println("Nombre invertido: " + invertido);
        sc.close();
    }
}
