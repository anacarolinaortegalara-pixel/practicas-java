import java.text.Normalizer;
import java.util.Locale;
import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Escribe un texto: ");
        String texto = entrada.nextLine();

        if (esPalindromo(texto)) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }
    }

    static boolean esPalindromo(String texto) {
        String limpio = Normalizer.normalize(texto.toLowerCase(Locale.ROOT),
                Normalizer.Form.NFD)
                .replaceAll("[\\u0301\\u0308]", "")
                .replaceAll("[^\\p{L}\\p{M}\\p{N}]+", "");
        limpio = Normalizer.normalize(limpio, Normalizer.Form.NFC);
        return !limpio.isEmpty() && limpio.equals(new StringBuilder(limpio).reverse().toString());
    }
}
