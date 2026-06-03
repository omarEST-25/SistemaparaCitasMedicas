import java.util.Scanner;
import service.LoginService;
import service.DoctorService;
import service.PacienteService;
import service.CitaService;
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LoginService loginService = new LoginService();
        DoctorService doctorService =
                new DoctorService();
        PacienteService pacienteService =
                new PacienteService();
        CitaService citaService =
                new CitaService();

        String usuario;
        String password;
        boolean acceso = false;

        System.out.println("=================================");
        System.out.println(" SISTEMA DE CITAS MEDICAS ");
        System.out.println("=================================");

        while (!acceso) {

            System.out.print("Usuario: ");
            usuario = scanner.nextLine();

            System.out.print("Contraseña: ");
            password = scanner.nextLine();

            if (loginService.validarLogin(usuario, password)) {

                acceso = true;
                System.out.println("\nAcceso concedido");

            } else {

                System.out.println("\nUsuario o contraseña incorrectos");
            }
        }

        int opcion = 0;

        while (opcion != 7) {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Registrar Doctor");
            System.out.println("2. Registrar Paciente");
            System.out.println("3. Crear Cita");
            System.out.println("4. Consultar Doctores");
            System.out.println("5. Consultar Pacientes");
            System.out.println("6. Consultar Citas");
            System.out.println("7. Salir");

            try {

                System.out.print("Seleccione una opción: ");
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {

                    case 1:
                        doctorService.registrarDoctor();
                        break;

                    case 2:
                        pacienteService.registrarPaciente();
                        break;

                    case 3:
                        citaService.registrarCita();
                        break;

                    case 4:
                        doctorService.consultarDoctores();
                        break;

                    case 5:
                        pacienteService.consultarPacientes();
                        break;

                    case 6:
                        citaService.consultarCitas();
                        break;

                    case 7:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida");
                }

            } catch (Exception e) {

                System.out.println("Error: debe ingresar un número.");
            }
        }

        scanner.close();
    }
}