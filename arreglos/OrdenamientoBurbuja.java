import java.util.Arrays;
import java.util.Scanner;

public class OrdenamientoBurbuja {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Cantidad de elementos: ");
        int cantidad = entrada.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que cero.");
            return;
        }

        int[] numeros = new int[cantidad];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Entero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        System.out.println("Arreglo original: " + Arrays.toString(numeros));
        ordenarBurbuja(numeros);
        System.out.println("Arreglo ordenado: " + Arrays.toString(numeros));
    }

    private static void ordenarBurbuja(int[] numeros) {
        for (int limite = numeros.length - 1; limite > 0; limite--) {
            boolean huboCambio = false;
            for (int i = 0; i < limite; i++) {
                if (numeros[i] > numeros[i + 1]) {
                    int temporal = numeros[i];
                    numeros[i] = numeros[i + 1];
                    numeros[i + 1] = temporal;
                    huboCambio = true;
                }
            }
            if (!huboCambio) {
                break;
            }
        }
    }
}
