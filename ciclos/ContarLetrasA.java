import java.util.Scanner;

public class ContarLetrasA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Escribe una palabra: ");
        String palabra = entrada.nextLine().trim();
        int total = 0;
        for (int i = 0; i < palabra.length(); i++) {
            char letra = Character.toLowerCase(palabra.charAt(i));
            if (letra == 'a') {
                total++;
            }
        }
        System.out.println("Cantidad de letras a: " + total);
    }
}
