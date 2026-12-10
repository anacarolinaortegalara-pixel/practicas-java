import java.util.Scanner;

public class ParesEImpares {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Entero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        int pares = 0;
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + (numeros.length - pares));
    }
}
