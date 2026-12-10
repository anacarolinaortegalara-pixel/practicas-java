import java.util.Locale;
import java.util.Scanner;

public class MediaDePositivos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        double suma = 0;
        int cantidad = 0;
        while (true) {
            System.out.print("Numero (negativo para terminar): ");
            double numero = entrada.nextDouble();
            if (!Double.isFinite(numero)) {
                System.out.println("Ingresa un valor finito.");
                continue;
            }
            if (numero < 0) {
                break;
            }
            if (numero > 0) {
                suma += numero;
                cantidad++;
            }
        }
        if (cantidad == 0) {
            System.out.println("No se ingresaron numeros positivos.");
        } else {
            System.out.printf(Locale.US, "Media: %.2f%n", suma / cantidad);
        }
    }
}
