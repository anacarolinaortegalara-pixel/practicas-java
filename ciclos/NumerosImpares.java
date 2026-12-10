import java.util.Scanner;

public class NumerosImpares {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Entero positivo: ");
        int limite = entrada.nextInt();
        if (limite < 1) {
            System.out.println("El limite debe ser positivo.");
            return;
        }
        long numero = 1;
        int cantidad = 0;
        System.out.print("Impares: ");
        do {
            System.out.print(numero + " ");
            cantidad++;
            numero += 2;
        } while (numero <= limite);
        System.out.println();
        System.out.println("Cantidad de impares: " + cantidad);
    }
}
