package cap08_cadenas;

/**
 * Problema 87: Ingrese su nombre y apellido, y obtenga esa información en mayúscula y separada por una coma: XXXXX, XXXXX.
 */
import java.util.Scanner;

public class Problema87 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String nom = scanner.nextLine();
        System.out.print("Apellido: ");
        String ape = scanner.nextLine();
        String nomape = (nom + ", " + ape).toUpperCase();
        System.out.println();
        System.out.println("Nombre y Apellido: " + nomape);
        scanner.close();
    }
}
