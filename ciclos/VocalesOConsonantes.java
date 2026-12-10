import java.util.Locale;
import java.util.Scanner;

public class VocalesOConsonantes {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.println("Introduce una letra por linea. Un espacio termina.");
        while (true) {
            System.out.print("Letra: ");
            String texto = entrada.nextLine();
            if (texto.equals(" ")) {
                break;
            }
            if (texto.codePointCount(0, texto.length()) != 1
                    || !Character.isLetter(texto.codePointAt(0))) {
                System.out.println("Ingresa una sola letra o un espacio.");
                continue;
            }
            String letra = texto.toLowerCase(Locale.ROOT);
            if ("aeiouáéíóúü".contains(letra)) {
                System.out.println("Vocal.");
            } else {
                System.out.println("Consonante.");
            }
        }
        System.out.println("Programa terminado.");
    }
}
