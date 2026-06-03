package service;

import java.io.BufferedReader;
import java.io.FileReader;

public class LoginService {

    public boolean validarLogin(String usuario,
                                String password) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "db/administradores.csv"));

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                String usuarioArchivo = datos[0];
                String passwordArchivo = datos[1];

                if (usuario.equals(usuarioArchivo)
                        && password.equals(passwordArchivo)) {

                    br.close();
                    return true;
                }
            }

            br.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        return false;
    }
}