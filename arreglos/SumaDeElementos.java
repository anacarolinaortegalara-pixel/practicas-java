import java.util.Scanner;

public class SumaDeElementos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Entero " + (i + 1) + ": ");
            numeros[i] = entrada.nextInt();
        }

        long suma = 0;
        for (int numero : numeros) {
            suma += numero;
        }
        System.out.println("Suma total: " + suma);
    }
}
