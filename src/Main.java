import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int cantidadAmigos;
        do {
            System.out.print("¿Cuántos amigos entran en el juego? (mínimo 2): ");
            cantidadAmigos = scanner.nextInt();
            scanner.nextLine();
        } while (cantidadAmigos < 2);

        String[] nombres = new String[cantidadAmigos];

        for (int i = 0; i < cantidadAmigos; i++) {
            String nombre;
            boolean repetido;
            do {
                System.out.print("Introduce el nombre del amigo " + (i + 1) + ": ");
                nombre = scanner.nextLine();
                repetido = false;
                for (int j = 0; j < i; j++) {
                    if (nombres[j].equalsIgnoreCase(nombre)) {
                        repetido = true;
                        break;
                    }
                }
            } while (repetido);
            nombres[i] = nombre;
        }

        String[] asignaciones = nombres.clone();

        boolean valido;
        do {
            valido = true;
            for (int i = asignaciones.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                String temp = asignaciones[i];
                asignaciones[i] = asignaciones[j];
                asignaciones[j] = temp;
            }
            for (int i = 0; i < cantidadAmigos; i++) {
                if (nombres[i].equals(asignaciones[i])) {
                    valido = false;
                    break;
                }
            }
        } while (!valido);

        System.out.println("\nLas parejas obtenidas son:\n");
        for (int i = 0; i < cantidadAmigos; i++) {
            System.out.println(nombres[i] + " -> " + asignaciones[i]);
        }

        scanner.close();
    }
}
