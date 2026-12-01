package cap08_cadenas;

/**
 * Problema 92: Según las siguientes especificaciones, genere un código basado en el nombre ingresado. 1.er carácter del código: Primer carácter del nombre. 2.o carácter del código: Tercer carácter del nombre. 3.er carácter del código: Último carácter del nombre. 4.o carácter del código: Cantidad de caracteres del nombre.
 */
import java.util.Scanner;

public class Problema92 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String n = scanner.next();
        String p = n.substring(0, 1);
        String t = n.length() >= 3 ? n.substring(2, 3) : "";
        String u = n.substring(n.length() - 1);
        String c = (p + t + u + n.length()).toUpperCase();
        System.out.println();
        System.out.println("Codigo: " + c);
        scanner.close();
    }
}
