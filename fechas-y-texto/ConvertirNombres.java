import java.util.Locale;
import java.util.Scanner;

public class ConvertirNombres {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;

        do {
            System.out.print("Nombre completo (o salir): ");
            nombre = entrada.nextLine().trim();

            if (!nombre.equalsIgnoreCase("salir")) {
                if (nombre.isEmpty()) {
                    System.out.println("Escribe un nombre.");
                } else {
                    System.out.println("En mayúsculas: " + nombre.toUpperCase(Locale.ROOT));
                }
            }
        } while (!nombre.equalsIgnoreCase("salir"));

        System.out.println("Programa terminado.");
    }
}
