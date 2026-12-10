import java.util.Locale;
import java.util.Scanner;

public class SalarioNeto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        Locale.setDefault(Locale.US);

        System.out.print("Salario bruto mensual: ");
        double bruto = entrada.nextDouble();
        System.out.print("Porcentaje de impuestos: ");
        double porcentaje = entrada.nextDouble();
        System.out.print("Deducciones adicionales: ");
        double deducciones = entrada.nextDouble();

        if (bruto < 0 || porcentaje < 0 || porcentaje > 100
                || deducciones < 0) {
            System.out.println("Revisa los importes y el porcentaje.");
            return;
        }

        double impuesto = bruto * (porcentaje / 100);
        double neto = bruto - impuesto - deducciones;
        System.out.printf("Impuesto mensual: $%.2f%n", impuesto);
        System.out.printf("Salario neto mensual: $%.2f%n", neto);
    }
}
