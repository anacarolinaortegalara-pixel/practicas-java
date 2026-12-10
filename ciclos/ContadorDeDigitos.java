import java.util.Scanner;

public class ContadorDeDigitos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Escribe un numero entero: ");
        long numero = entrada.nextLong();
        int digitos = 0;
        do {
            numero /= 10;
            digitos++;
        } while (numero != 0);
        System.out.println("Cantidad de digitos: " + digitos);
    }
}
