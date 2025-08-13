import java.util.Scanner;

public class veterinaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tipo de animal (perro, gato, ave, otro): ");
        String animal = sc.next().toLowerCase();

        System.out.print("Ingrese la edad de la mascota: ");
        int edad = sc.nextInt();

        String veterinario = "";
        boolean vacunaExtra = false;

        switch (animal) {
            case "perro":
                veterinario = "Veterinario Canino";
                if (edad > 5) vacunaExtra = true;
                break;
            case "gato":
                veterinario = "Veterinario Felino";
                if (edad > 5) vacunaExtra = true;
                break;
            case "ave":
                veterinario = "Veterinario de Aves";
                break;
            default:
                veterinario = "Veterinario General";
                break;
        }

        System.out.println("Veterinario asignado: " + veterinario);
        if (vacunaExtra) {
            System.out.println("Se recomienda una vacunación adicional.");
        }
        sc.close();
    }
}
