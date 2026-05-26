package main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Read extends JFrame implements ActionListener {

    JTextArea area;
    JScrollPane scroll;
    JButton btnCerrar;

    public Read() {

        this.setLayout(null);

        area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        scroll = new JScrollPane(area);
        scroll.setBounds(20, 20, 440, 300);
        this.add(scroll);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(180, 335, 120, 30);
        this.add(btnCerrar);
        btnCerrar.addActionListener(this);

        mostrar();

    }

    public void mostrar() {

        Conexion objetoConexion = new Conexion();

        String consulta = "SELECT * FROM personas";

        try {

            Connection conexion = objetoConexion.establecerConexion();

            Statement st = conexion.createStatement();

            ResultSet rs = st.executeQuery(consulta);

            area.setText("");

            while (rs.next()) {

                area.append(
                    "ID: "      + rs.getInt("id")        +
                    " | Nombre: " + rs.getString("nombre") +
                    " | Correo: " + rs.getString("correo") +
                    "\n"
                );

            }

        } catch (Exception e) {

            area.setText("Error: " + e.toString());

        }

    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCerrar) {
            this.dispose();
        }

    }

}
