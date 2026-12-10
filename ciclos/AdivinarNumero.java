import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class AdivinarNumero {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        int secreto = ThreadLocalRandom.current().nextInt(1, 101);
        int intento;
        System.out.println("Adivina el numero secreto entre 1 y 100.");
        do {
            System.out.print("Tu intento: ");
            intento = entrada.nextInt();
            if (intento < 1 || intento > 100) {
                System.out.println("Ingresa un numero del 1 al 100.");
            } else if (intento < secreto) {
                System.out.println("Demasiado bajo.");
            } else if (intento > secreto) {
                System.out.println("Demasiado alto.");
            }
        } while (intento != secreto);
        System.out.println("Adivinaste. El numero era " + secreto + ".");
    }
}
