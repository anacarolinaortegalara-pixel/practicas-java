import java.util.Arrays;
import java.util.Scanner;

public class InvertirElementos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[6];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Entero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        for (int i = 0; i < numeros.length / 2; i++) {
            int opuesto = numeros.length - 1 - i;
            int temporal = numeros[i];
            numeros[i] = numeros[opuesto];
            numeros[opuesto] = temporal;
        }
        System.out.println("Arreglo invertido: " + Arrays.toString(numeros));
    }
}
