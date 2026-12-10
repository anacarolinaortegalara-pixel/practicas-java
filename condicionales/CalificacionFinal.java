import java.util.Locale;
import java.util.Scanner;

public class CalificacionFinal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Calificacion de parciales: ");
        double parciales = entrada.nextDouble();
        System.out.print("Calificacion del proyecto: ");
        double proyecto = entrada.nextDouble();
        System.out.print("Calificacion del examen final: ");
        double examen = entrada.nextDouble();

        if (valida(parciales) && valida(proyecto) && valida(examen)) {
            double promedio = parciales * 0.40 + proyecto * 0.30 + examen * 0.30;
            System.out.printf("Promedio final: %.2f%n", promedio);
        } else {
            System.out.println("Las calificaciones deben estar entre 0 y 100.");
        }
    }

    private static boolean valida(double nota) {
        return nota >= 0 && nota <= 100;
    }
}
