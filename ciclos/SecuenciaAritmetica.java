import java.util.Scanner;

public class SecuenciaAritmetica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(java.util.Locale.US);
        System.out.print("Primer numero: ");
        int primero = entrada.nextInt();
        System.out.print("Diferencia positiva: ");
        int diferencia = entrada.nextInt();
        System.out.print("Numero maximo: ");
        int maximo = entrada.nextInt();
        if (diferencia <= 0 || primero > maximo) {
            System.out.println("La diferencia debe ser positiva y el inicio no debe superar el maximo.");
            return;
        }
        long termino = primero;
        System.out.print("Secuencia: ");
        do {
            System.out.print(termino + " ");
            termino += diferencia;
        } while (termino <= maximo);
        System.out.println();
    }
}
