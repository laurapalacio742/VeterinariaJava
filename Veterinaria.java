import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Veterinaria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Mascota> mascotas = new ArrayList<>();
        List<Cita> citas = new ArrayList<>();

        System.out.println("--- REGISTRO DE MASCOTAS ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("\nIngresa los datos de la mascota #" + (i + 1) + ":");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("Tipo de animal (perro, gato, etc.): ");
            String tipoAnimal = scanner.nextLine();
            System.out.print("Edad: ");
            int edad = scanner.nextInt();
            scanner.nextLine(); 

            mascotas.add(new Mascota(nombre, tipoAnimal, edad));
        }

        System.out.println("\n--- AGENDAR CITAS ---");
        for (int i = 0; i < 2; i++) {
            System.out.println("\nAgendando cita #" + (i + 1) + ":");

            System.out.println("Mascotas disponibles:");
            for (int j = 0; j < mascotas.size(); j++) {
                System.out.println((j + 1) + ". " + mascotas.get(j).nombre + " (" + mascotas.get(j).tipoAnimal + ")");
            }

            System.out.print("Selecciona el número de la mascota para la cita: ");
            int indiceMascota = scanner.nextInt() - 1;
            scanner.nextLine();

            Mascota mascotaSeleccionada = mascotas.get(indiceMascota);

            System.out.print("Fecha de la cita (ej. 12-09-2025): ");
            String fecha = scanner.nextLine();
            System.out.print("Hora de la cita (ej. 10:00 AM): ");
            String hora = scanner.nextLine();
            System.out.print("Motivo de la cita: ");
            String motivo = scanner.nextLine();

            citas.add(new Cita(fecha, hora, motivo, mascotaSeleccionada));
        }

        scanner.close();

        System.out.println("\n--- CITAS AGENDADAS ---");
        if (citas.isEmpty()) {
            System.out.println("No hay citas agendadas...");
        } else {
            for (Cita cita : citas) {
                System.out.printf("Cita para %s (%s) el %s a las %s por %s.\n",
                    cita.mascota.nombre,
                    cita.mascota.tipoAnimal,
                    cita.fecha,
                    cita.hora,
                    cita.motivo);
            }
        }
    }
}