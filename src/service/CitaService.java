package service;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;



public class CitaService {

    public void registrarCita() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE CITA ===");

        System.out.print("ID cita: ");
        String id = scanner.nextLine();

        System.out.print("Fecha (dd/mm/aaaa): ");
        String fecha = scanner.nextLine();

        System.out.print("Hora (hh:mm): ");
        String hora = scanner.nextLine();

        System.out.print("Motivo: ");
        String motivo = scanner.nextLine();

        System.out.print("ID Doctor: ");
        String idDoctor = scanner.nextLine();

        System.out.print("ID Paciente: ");
        String idPaciente = scanner.nextLine();

        try {

            FileWriter writer =
                    new FileWriter(
                            "db/citas.csv",
                            true);

            writer.write(
                    id + "," +
                            fecha + "," +
                            hora + "," +
                            motivo + "," +
                            idDoctor + "," +
                            idPaciente + "\n");

            writer.close();

            System.out.println(
                    "Cita registrada correctamente");

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
    public void consultarCitas() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "db/citas.csv"));

            String linea;

            System.out.println("\n=== LISTA DE CITAS ===");

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                System.out.println(
                        "ID: " + datos[0] +
                                " | Fecha: " + datos[1] +
                                " | Hora: " + datos[2] +
                                " | Motivo: " + datos[3] +
                                " | Doctor: " + datos[4] +
                                " | Paciente: " + datos[5]);
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}