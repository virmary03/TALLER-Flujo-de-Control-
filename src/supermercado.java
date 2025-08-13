import java.util.Scanner;

public class supermercado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el total de la compra: ");
        double total = sc.nextDouble();

        System.out.print("Ingrese la cantidad de productos comprados: ");
        int cantidad = sc.nextInt();

        System.out.print("¿Tienes membresía (Si / No)? ");
        String membresia = sc.next();

        if (membresia.equalsIgnoreCase("Si")) {
            total = total * 0.90;
        }

        if (cantidad > 10) {
            total = total * 0.95;
        }

        System.out.println("El total a pagar es: $" + total);
        sc.close();
    }
}
