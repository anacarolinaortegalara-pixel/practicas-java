import java.util.Locale;
import java.util.Scanner;

public class PromedioTresNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Primer numero: ");
        double primero = entrada.nextDouble();
        System.out.print("Segundo numero: ");
        double segundo = entrada.nextDouble();
        System.out.print("Tercer numero: ");
        double tercero = entrada.nextDouble();

        double promedio = (primero + segundo + tercero) / 3;
        System.out.printf("Promedio: %.2f%n", promedio);
    }
}
