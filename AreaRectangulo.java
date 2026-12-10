import java.util.Locale;
import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Base: ");
        double base = entrada.nextDouble();
        System.out.print("Altura: ");
        double altura = entrada.nextDouble();

        if (base <= 0 || altura <= 0) {
            System.out.println("Las medidas deben ser mayores que cero.");
            return;
        }

        double area = base * altura;
        System.out.printf("Area: %.2f unidades cuadradas%n", area);
    }
}
