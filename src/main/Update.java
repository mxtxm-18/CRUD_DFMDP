package main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JOptionPane;

public class Update {

    public void actualizar(int id, String nombre, String correo) {

        Conexion objetoConexion = new Conexion();

        String consulta = "UPDATE personas SET nombre=?, correo=? WHERE id=?";

        try {

            Connection conexion = objetoConexion.establecerConexion();

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setInt(3, id);

            ps.execute();

            JOptionPane.showMessageDialog(null, "Datos Actualizados");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());

        }

    }

}
