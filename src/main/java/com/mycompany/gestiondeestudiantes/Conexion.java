/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestiondeestudiantes;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Elia
 */

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/controlescolardb";

    private static final String USER = "root";
    private static final String PASSWORD = "Madai1234!";

    public static Connection conectar() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Conexión exitosa");

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

        return con;
    }
}
