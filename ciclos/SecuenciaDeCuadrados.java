import java.util.Scanner;

public class SecuenciaDeCuadrados {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Entero positivo: ");
        int limite = entrada.nextInt();
        if (limite < 1) {
            System.out.println("El limite debe ser positivo.");
            return;
        }
        long numero = 1;
        System.out.print("Cuadrados: ");
        do {
            System.out.print((numero * numero) + " ");
            numero++;
        } while (numero <= limite);
        System.out.println();
    }
}
