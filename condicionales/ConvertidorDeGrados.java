import java.util.Locale;
import java.util.Scanner;

public class ConvertidorDeGrados {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Temperatura en Celsius: ");
        double celsius = entrada.nextDouble();

        if (!Double.isFinite(celsius) || celsius < -273.15) {
            System.out.println("Temperatura fuera del rango fisico.");
            return;
        }

        System.out.println("1. Fahrenheit");
        System.out.println("2. Kelvin");
        System.out.print("Opcion: ");
        int opcion = entrada.nextInt();

        switch (opcion) {
            case 1 -> System.out.printf("Resultado: %.2f F%n", celsius * 9 / 5 + 32);
            case 2 -> System.out.printf("Resultado: %.2f K%n", celsius + 273.15);
            default -> System.out.println("Opcion no valida.");
        }
    }
}
