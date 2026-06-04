/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestiondeestudiantes;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;
/**
 *
 * @author Elia
 */

public class EstudianteDAO {

    public void agregarEstudiante(Estudiante e) {

        String sql =
                "INSERT INTO estudiantes(nombre, matricula, carrera_id) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getMatricula());
            ps.setInt(3, e.getCarreraId());

            ps.executeUpdate();

            System.out.println("Estudiante agregado correctamente");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void eliminarEstudiante(String matricula) {

        String sql =
                "DELETE FROM estudiantes WHERE matricula = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula);

            ps.executeUpdate();

            System.out.println("Estudiante eliminado correctamente");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void buscarEstudiante(String matricula) {

        String sql =
                "SELECT * FROM estudiantes WHERE matricula = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, matricula);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Matrícula: " + rs.getString("matricula"));

            } else {

                System.out.println("No se encontró el estudiante");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void agregarMateria(String nombre) {

        String sql =
                "INSERT INTO materias(nombre) VALUES(?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            ps.executeUpdate();

            System.out.println("Materia agregada");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void asignarCalificacion(int estudianteId,
                                    int materiaId,
                                    double calificacion) {

        String sql =
                "INSERT INTO calificaciones(estudiante_id,materia_id,calificacion) VALUES(?,?,?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, estudianteId);
            ps.setInt(2, materiaId);
            ps.setDouble(3, calificacion);

            ps.executeUpdate();

            System.out.println("Calificación registrada");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarInformacion() {

        String sql =
                "SELECT e.nombre AS estudiante, " +
                "c.nombre AS carrera, " +
                "m.nombre AS materia, " +
                "ca.calificacion " +
                "FROM estudiantes e " +
                "INNER JOIN carreras c ON e.carrera_id = c.id " +
                "INNER JOIN calificaciones ca ON e.id = ca.estudiante_id " +
                "INNER JOIN materias m ON m.id = ca.materia_id";

        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        "Estudiante: " + rs.getString("estudiante")
                        + " | Carrera: " + rs.getString("carrera")
                        + " | Materia: " + rs.getString("materia")
                        + " | Calificación: " + rs.getDouble("calificacion")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}