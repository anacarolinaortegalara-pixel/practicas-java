import java.util.Locale;
import java.util.Scanner;

public class MedidasCirculo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Radio: ");
        double radio = entrada.nextDouble();

        if (!Double.isFinite(radio) || radio <= 0) {
            System.out.println("El radio debe ser un número positivo y finito.");
            return;
        }

        System.out.printf(Locale.US, "Área: %.2f%n", calcularArea(radio));
        System.out.printf(Locale.US, "Perímetro: %.2f%n", calcularPerimetro(radio));
    }

    static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }
}
