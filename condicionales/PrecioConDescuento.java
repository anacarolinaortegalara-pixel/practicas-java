import java.util.Locale;
import java.util.Scanner;

public class PrecioConDescuento {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Precio original: ");
        double precio = entrada.nextDouble();
        double descuento;

        if (!Double.isFinite(precio) || precio < 0) {
            System.out.println("Ingresa un precio valido.");
            return;
        } else if (precio <= 100) {
            descuento = 0;
        } else if (precio <= 200) {
            descuento = 0.10;
        } else if (precio <= 500) {
            descuento = 0.20;
        } else {
            descuento = 0.25;
        }

        double total = precio * (1 - descuento);
        System.out.printf("Descuento: %.0f%%%n", descuento * 100);
        System.out.printf("Precio final: $%.2f%n", total);
    }
}
