import java.math.BigInteger;
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Entero no negativo: ");
        int numero = entrada.nextInt();
        if (numero < 0) {
            System.out.println("El factorial requiere un entero no negativo.");
            return;
        }
        BigInteger factorial = BigInteger.ONE;
        for (long i = 2; i <= numero; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }
        System.out.println("Factorial: " + factorial);
    }
}
