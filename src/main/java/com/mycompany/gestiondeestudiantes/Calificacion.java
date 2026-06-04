/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestiondeestudiantes;

/**
 *
 * @author Elia
 */

public class Calificacion {

    private int id;
    private int estudianteId;
    private int materiaId;
    private double calificacion;

    public Calificacion() {
    }

    public Calificacion(int id, int estudianteId,
                        int materiaId, double calificacion) {

        this.id = id;
        this.estudianteId = estudianteId;
        this.materiaId = materiaId;
        this.calificacion = calificacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
}