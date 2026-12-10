import java.util.Locale;
import java.util.Scanner;

public class EdadParaVotar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Edad en anios: ");
        int edad = entrada.nextInt();

        if (edad < 0) {
            System.out.println("La edad no puede ser negativa.");
        } else if (edad >= 18) {
            System.out.println("Cumple la edad minima para votar.");
        } else {
            System.out.println("Todavia no cumple la edad minima para votar.");
        }
    }
}
