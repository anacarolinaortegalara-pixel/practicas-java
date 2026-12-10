import java.util.Locale;
import java.util.Scanner;

public class IndiceMasaCorporal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Peso en kilogramos: ");
        double peso = entrada.nextDouble();
        System.out.print("Altura en metros: ");
        double altura = entrada.nextDouble();

        if (peso <= 0 || altura <= 0) {
            System.out.println("El peso y la altura deben ser positivos.");
            return;
        }

        double imc = peso / (altura * altura);
        System.out.printf("IMC: %.2f kg/m^2%n", imc);
    }
}
