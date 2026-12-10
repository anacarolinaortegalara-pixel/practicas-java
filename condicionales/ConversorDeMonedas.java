import java.util.Locale;
import java.util.Scanner;

public class ConversorDeMonedas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Cantidad en pesos mexicanos: ");
        double pesos = entrada.nextDouble();
        if (!Double.isFinite(pesos) || pesos < 0) {
            System.out.println("Ingresa una cantidad valida.");
            return;
        }

        System.out.println("Tasas fijas de ejemplo, uso escolar.");
        System.out.println("USD EUR THB JPY KRW AUD PEN CAD VES ARS");
        System.out.print("Codigo de moneda: ");
        String moneda = entrada.next().toUpperCase(Locale.ROOT);

        // Unidades de moneda extranjera por cada peso mexicano.
        double tasa = switch (moneda) {
            case "USD" -> 0.055;
            case "EUR" -> 0.050;
            case "THB" -> 1.80;
            case "JPY" -> 8.30;
            case "KRW" -> 76.00;
            case "AUD" -> 0.085;
            case "PEN" -> 0.20;
            case "CAD" -> 0.076;
            case "VES" -> 20.00;
            case "ARS" -> 80.00;
            default -> 0;
        };

        if (tasa == 0) {
            System.out.println("Codigo de moneda no valido.");
        } else {
            System.out.printf("Resultado: %.2f %s%n", pesos * tasa, moneda);
        }
    }
}
