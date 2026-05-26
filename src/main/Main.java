package main;

import javax.swing.*;
import java.awt.Color;

public class Main {

    public static void main(String[] args) {

        Interfaz principal = new Interfaz();

        principal.setTitle("CRUD JAVA MYSQL");
        principal.setBounds(100, 100, 510, 240);
        principal.setLocationRelativeTo(null);
        principal.getContentPane().setBackground(Color.BLUE);
        principal.setVisible(true);
        principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

}
