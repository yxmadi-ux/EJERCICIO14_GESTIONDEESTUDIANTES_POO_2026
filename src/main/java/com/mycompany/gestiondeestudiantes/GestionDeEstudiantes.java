/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestiondeestudiantes;
import java.util.Scanner;

/**
 *
 * @author Elia
 */

public class GestionDeEstudiantes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EstudianteDAO dao = new EstudianteDAO();

        int opcion;

        do {

            System.out.println("\n===== CONTROL ESCOLAR =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Buscar estudiante");
            System.out.println("3. Eliminar estudiante");
            System.out.println("4. Agregar materia");
            System.out.println("5. Asignar calificación");
            System.out.println("6. Mostrar información");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){

                case 1:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();

                    System.out.print("ID Carrera: ");
                    int carrera = sc.nextInt();

                    Estudiante e =
                        new Estudiante(
                                0,
                                nombre,
                                matricula,
                                carrera
                        );

                    dao.agregarEstudiante(e);

                    break;

                case 2:

                    System.out.print("Matrícula: ");
                    dao.buscarEstudiante(sc.nextLine());

                    break;

                case 3:

                    System.out.print("Matrícula: ");
                    dao.eliminarEstudiante(sc.nextLine());

                    break;

                case 4:

                    System.out.print("Nombre materia: ");
                    dao.agregarMateria(sc.nextLine());

                    break;

                case 5:

                    System.out.print("ID Estudiante: ");
                    int idEst = sc.nextInt();

                    System.out.print("ID Materia: ");
                    int idMat = sc.nextInt();

                    System.out.print("Calificación: ");
                    double cal = sc.nextDouble();

                    dao.asignarCalificacion(
                            idEst,
                            idMat,
                            cal
                    );

                    break;

                case 6:

                    dao.mostrarInformacion();

                    break;
            }

        } while(opcion != 0);

        sc.close();
    }
}