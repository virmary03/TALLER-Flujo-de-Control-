import java.util.Scanner;

public class parqueadero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de vehículo (auto, moto, bicicleta): ");
        String vehiculo = sc.next().toLowerCase();

        System.out.print("Ingrese la hora de llegada (0-23): ");
        int hora = sc.nextInt();

        double costo = 0;

        switch (vehiculo) {
            case "auto":
                costo = 5000;
                break;
            case "moto":
                costo = 3000;
                break;
            case "bicicleta":
                costo = 1000;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                sc.close();
                return;
        }

        if (hora >= 20) { // después de las 8pm
            costo += costo * 0.20; // recargo 20%
        }

        System.out.println("El costo total del parqueo es: $" + costo);
        sc.close();
    }
}
