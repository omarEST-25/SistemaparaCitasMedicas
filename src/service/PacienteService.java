package service;
import model.Paciente;

import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class PacienteService {

    public void registrarPaciente() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE PACIENTE ===");

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        Paciente paciente =
                new Paciente(
                        id,
                        nombre);

        try {

            FileWriter writer =
                    new FileWriter(
                            "db/pacientes.csv",
                            true);

            writer.write(
                    paciente.toString()
                            + "\n");

            writer.close();

            System.out.println(
                    "Paciente registrado correctamente");

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                            + e.getMessage());
        }
    }
    public void consultarPacientes() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "db/pacientes.csv"));

            String linea;

            System.out.println("\n=== LISTA DE PACIENTES ===");

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                System.out.println(
                        "ID: " + datos[0] +
                                " | Nombre: " + datos[1]);
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}