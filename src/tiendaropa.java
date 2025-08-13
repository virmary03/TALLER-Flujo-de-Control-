import java.util.Scanner;

public class tiendaropa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de prenda (camisa, pantalon, chaqueta): ");
        String prenda = sc.next().toLowerCase();

        System.out.print("Ingrese la cantidad de prendas: ");
        int cantidad = sc.nextInt();

        double precioUnitario = 0;

        switch (prenda) {
            case "camisa":
                precioUnitario = 30000;
                break;
            case "pantalon":
                precioUnitario = 50000;
                break;
            case "chaqueta":
                precioUnitario = 80000;
                break;
            default:
                System.out.println("Tipo de prenda no válido.");
                sc.close();
                return;
        }

        double total = precioUnitario * cantidad;

        if (cantidad > 5) {
            total -= total * 0.15; // descuento del 15%
        }

        System.out.println("El total a pagar es: $" + total);
        sc.close();
    }
}
