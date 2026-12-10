import java.util.Locale;
import java.util.Scanner;

public class CalculadoraConMenu {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        String continuar;
        do {
            System.out.println("1. Suma   2. Resta   3. Multiplicacion   4. Division");
            System.out.print("Opcion: ");
            int opcion = entrada.nextInt();
            if (opcion < 1 || opcion > 4) {
                System.out.println("Opcion no valida.");
            } else {
                System.out.print("Primer numero: ");
                double primero = entrada.nextDouble();
                System.out.print("Segundo numero: ");
                double segundo = entrada.nextDouble();
                if (opcion == 4 && segundo == 0) {
                    System.out.println("No se puede dividir entre cero.");
                } else {
                    double resultado = switch (opcion) {
                        case 1 -> primero + segundo;
                        case 2 -> primero - segundo;
                        case 3 -> primero * segundo;
                        default -> primero / segundo;
                    };
                    System.out.printf(Locale.US, "Resultado: %.2f%n", resultado);
                }
            }
            do {
                System.out.print("Continuar (s/n): ");
                continuar = entrada.next();
            } while (!continuar.equalsIgnoreCase("s") && !continuar.equalsIgnoreCase("n"));
        } while (continuar.equalsIgnoreCase("s"));
        System.out.println("Calculadora cerrada.");
    }
}
