/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestiondeestudiantes;

/**
 *
 * @author Elia
 */
public class Estudiante {

    private int id;
    private String nombre;
    private String matricula;
    private int carreraId;

    public Estudiante() {
    }

    public Estudiante(int id, String nombre,
                      String matricula, int carreraId) {

        this.id = id;
        this.nombre = nombre;
        this.matricula = matricula;
        this.carreraId = carreraId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getCarreraId() {
        return carreraId;
    }

    public void setCarreraId(int carreraId) {
        this.carreraId = carreraId;
    }
}



