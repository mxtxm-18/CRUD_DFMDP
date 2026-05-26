package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Interfaz extends JFrame implements ActionListener {

    JLabel lblId, lblNombre, lblCorreo, lblIdNota;
    JTextField txtId, txtNombre, txtCorreo;
    JButton btnGuardar, btnMostrar, btnActualizar, btnEliminar;

    public Interfaz() {
        this.setLayout(null);

        this.getContentPane().setBackground(new Color(30, 80, 160));

        // ID
        lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 100, 30);
        lblId.setForeground(Color.WHITE);
        this.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 150, 30);
        this.add(txtId);

        // Nota a la par del ID
        lblIdNota = new JLabel("Usar solo para actualizar y eliminar");
        lblIdNota.setBounds(275, 20, 280, 30);
        lblIdNota.setForeground(Color.WHITE);
        this.add(lblIdNota);

        // Nombre
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 60, 100, 30);
        lblNombre.setForeground(Color.WHITE);
        this.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 60, 150, 30);
        this.add(txtNombre);

        // Correo
        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20, 100, 100, 30);
        lblCorreo.setForeground(Color.WHITE);
        this.add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(120, 100, 150, 30);
        this.add(txtCorreo);

        // Botones
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 150, 100, 30);
        this.add(btnGuardar);

        btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(130, 150, 100, 30);
        this.add(btnMostrar);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(240, 150, 110, 30);
        this.add(btnActualizar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(360, 150, 100, 30);
        this.add(btnEliminar);

        // Eventos
        btnGuardar.addActionListener(this);
        btnMostrar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnEliminar.addActionListener(this);

    }

    public void actionPerformed(ActionEvent e) {

        // CREATE
        if (e.getSource() == btnGuardar) {
            Create crear = new Create();
            crear.insertar(
                    txtNombre.getText(),
                    txtCorreo.getText()
            );
        }

        // READ
        if (e.getSource() == btnMostrar) {
            Read ventanaRead = new Read();
            ventanaRead.setTitle("Listado de Personas");
            ventanaRead.setBounds(150, 150, 500, 410);
            ventanaRead.setLocationRelativeTo(null);
            ventanaRead.setVisible(true);
        }

        // UPDATE
        if (e.getSource() == btnActualizar) {
            Update actualizar = new Update();
            actualizar.actualizar(
                    Integer.parseInt(txtId.getText()),
                    txtNombre.getText(),
                    txtCorreo.getText()
            );
        }

        // DELETE
        if (e.getSource() == btnEliminar) {
            Delete eliminar = new Delete();
            eliminar.eliminar(
                    Integer.parseInt(txtId.getText())
            );
        }

    }

}