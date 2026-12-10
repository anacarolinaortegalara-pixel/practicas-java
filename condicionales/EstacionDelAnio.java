import java.util.Locale;
import java.util.Scanner;

public class EstacionDelAnio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Numero de mes (1 a 12): ");
        int mes = entrada.nextInt();

        String estacion = switch (mes) {
            case 12, 1, 2 -> "Invierno";
            case 3, 4, 5 -> "Primavera";
            case 6, 7, 8 -> "Verano";
            case 9, 10, 11 -> "Otonio";
            default -> "Mes no valido";
        };
        System.out.println(estacion);
    }
}
