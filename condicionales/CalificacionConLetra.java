import java.util.Locale;
import java.util.Scanner;

public class CalificacionConLetra {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Calificacion numerica: ");
        double nota = entrada.nextDouble();
        char letra;

        if (!(nota >= 0 && nota <= 100)) {
            System.out.println("La calificacion debe estar entre 0 y 100.");
            return;
        } else if (nota >= 90) {
            letra = 'A';
        } else if (nota >= 80) {
            letra = 'B';
        } else if (nota >= 70) {
            letra = 'C';
        } else if (nota >= 60) {
            letra = 'D';
        } else {
            letra = 'F';
        }
        System.out.println("Calificacion con letra: " + letra);
    }
}
