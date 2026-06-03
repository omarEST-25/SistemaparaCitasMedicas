package service;

import model.Doctor;

import java.io.FileWriter;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class DoctorService {

    public void registrarDoctor() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE DOCTOR ===");

        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();

        Doctor doctor =
                new Doctor(
                        id,
                        nombre,
                        especialidad);

        try {

            FileWriter writer =
                    new FileWriter(
                            "db/doctores.csv",
                            true);

            writer.write(
                    doctor.toString()
                            + "\n");

            writer.close();

            System.out.println(
                    "Doctor registrado correctamente");

        } catch (Exception e) {

            System.out.println(
                    "Error: "
                            + e.getMessage());
        }
    }

    public void consultarDoctores() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "db/doctores.csv"));

            String linea;

            System.out.println("\n=== LISTA DE DOCTORES ===");

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                System.out.println(
                        "ID: " + datos[0] +
                                " | Nombre: " + datos[1] +
                                " | Especialidad: " + datos[2]);
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}