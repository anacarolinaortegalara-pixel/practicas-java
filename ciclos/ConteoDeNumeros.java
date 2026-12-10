import java.util.Scanner;

public class ConteoDeNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Cantidad de numeros: ");
        int cantidad = entrada.nextInt();
        if (cantidad < 0) {
            System.out.println("La cantidad no puede ser negativa.");
            return;
        }
        int positivos = 0, negativos = 0, ceros = 0;
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            double numero = entrada.nextDouble();
            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else if (numero == 0) {
                ceros++;
            } else {
                System.out.println("Numero no valido.");
                return;
            }
        }
        System.out.printf("Mayores que 0: %d | Menores que 0: %d | Iguales a 0: %d%n",
                positivos, negativos, ceros);
    }
}
