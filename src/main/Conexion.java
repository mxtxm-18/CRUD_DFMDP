package main;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    Connection conectar = null;

    String usuario = "root";
    String contraseña = "admin";

    String cadena = "jdbc:mysql://localhost:3306/crud_java?useSSL=false&serverTimezone=UTC";

    public Connection establecerConexion() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conectar = DriverManager.getConnection(cadena, usuario, contraseña);

            System.out.println("Conexión Exitosa");

        } catch (Exception e) {

            System.out.println("Error en conexión");
            e.printStackTrace();

        }

        return conectar;

    }

}
