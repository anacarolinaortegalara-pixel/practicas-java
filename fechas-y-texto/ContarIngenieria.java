import java.text.Normalizer;
import java.util.Locale;
import java.util.Scanner;

public class ContarIngenieria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Escribe un texto: ");
        String texto = Normalizer.normalize(entrada.nextLine(), Normalizer.Form.NFC);

        String[] palabras = texto.toLowerCase(Locale.ROOT)
                .split("[^\\p{L}\\p{M}\\p{N}_]+");
        int total = 0;

        for (String palabra : palabras) {
            if (palabra.equals("ingeniería")) {
                total++;
            }
        }
        System.out.println("Apariciones de ingeniería: " + total);
    }
}
