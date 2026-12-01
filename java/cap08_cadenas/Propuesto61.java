package cap08_cadenas;

/**
 * Propuesto 61: Mensaje de bienvenida personalizado
 */
import java.util.Scanner;

public class Propuesto61 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine().trim();
        String mensaje = "Bienvenido: Sr(a) " + nombre + ", a su tienda de preferencia";
        System.out.println(mensaje);
        sc.close();
    }
}
