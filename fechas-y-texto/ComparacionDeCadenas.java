import java.util.Scanner;

public class ComparacionDeCadenas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Primera cadena: ");
        String primera = entrada.nextLine();
        System.out.print("Segunda cadena: ");
        String segunda = entrada.nextLine();

        if (primera.length() == segunda.length()) {
            System.out.println("Las cadenas tienen la misma longitud.");
        } else {
            System.out.println("Las cadenas tienen distinta longitud.");
        }

        if (primera.equals(segunda)) {
            System.out.println("El contenido es igual.");
        } else {
            System.out.println("El contenido es diferente.");
        }
    }
}
