import java.util.Scanner;

public class VerificarEdad {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Edad en años: ");
        int edad = entrada.nextInt();

        if (edad < 0) {
            System.out.println("La edad no puede ser negativa.");
        } else if (puedeVotar(edad)) {
            System.out.println("Cumple la edad mínima para votar.");
        } else {
            System.out.println("Todavía no cumple la edad mínima para votar.");
        }
    }

    static boolean puedeVotar(int edad) {
        return edad >= 18;
    }
}
