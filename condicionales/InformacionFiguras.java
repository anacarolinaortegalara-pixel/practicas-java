import java.util.Locale;
import java.util.Scanner;

public class InformacionFiguras {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.println("Circulo, triangulo, cuadrado, rectangulo o pentagono");
        System.out.print("Nombre de la figura: ");
        String figura = entrada.nextLine().trim().toLowerCase(Locale.ROOT);

        String informacion = switch (figura) {
            case "circulo", "círculo" -> "Area: pi por el radio al cuadrado.";
            case "triangulo", "triángulo" -> "Area: base por altura entre dos.";
            case "cuadrado" -> "Area: lado por lado.";
            case "rectangulo", "rectángulo" -> "Area: base por altura.";
            case "pentagono", "pentágono" -> "Tiene cinco lados.";
            default -> "Figura no incluida en el programa.";
        };

        System.out.println(informacion);
    }
}
