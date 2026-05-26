package main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JOptionPane;

public class Create {

    public void insertar(String nombre, String correo) {

        Conexion objetoConexion = new Conexion();

        String consulta = "INSERT INTO personas(nombre, correo) VALUES (?, ?)";

        try {

            Connection conexion = objetoConexion.establecerConexion();

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setString(1, nombre);
            ps.setString(2, correo);

            ps.execute();

            JOptionPane.showMessageDialog(null, "Datos Guardados");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());

        }

    }

}
