import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConversionDeFechas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Fecha (YYYY-MM-DD): ");
        String texto = entrada.nextLine().trim();

        if (!texto.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            System.out.println("Usa el formato YYYY-MM-DD.");
            return;
        }

        try {
            LocalDate fecha = LocalDate.parse(texto);
            System.out.println("Una semana despues: " + fecha.plusWeeks(1));
            System.out.println("Un mes antes: " + fecha.minusMonths(1));
        } catch (DateTimeParseException error) {
            System.out.println("La fecha ingresada no existe.");
        }
    }
}
