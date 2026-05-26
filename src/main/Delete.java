package main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JOptionPane;

public class Delete {

    public void eliminar(int id) {

        Conexion objetoConexion = new Conexion();

        String consulta = "DELETE FROM personas WHERE id=?";

        try {

            Connection conexion = objetoConexion.establecerConexion();

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setInt(1, id);

            ps.execute();

            JOptionPane.showMessageDialog(null, "Registro Eliminado");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());

        }

    }

}
