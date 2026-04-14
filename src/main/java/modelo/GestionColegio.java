/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */

import java.util.ArrayList;
import java.util.Collections;

public class GestionColegio {
    

    private ArrayList<Profesor> profesores = new ArrayList<>();
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void listarEstudiantes() {
        System.out.println("===== LISTA DE ESTUDIANTES =====");
        for (Estudiante e : estudiantes) {
            e.mostrarInfo();
            System.out.println("-------------------");
        }
    }

    public void listarProfesoresPorSalario() {
        System.out.println("===== PROFESORES POR SALARIO (Mayor a Menor) =====");

        
        Collections.sort(profesores, (p1, p2) -> 
            Double.compare(p2.calcularPago(true), p1.calcularPago(true)));

        double totalPrestaciones = 0;

        for (Profesor p : profesores) {
            p.mostrarInfo();
            double prest = p.calcularPrestaciones();
            System.out.println("Prestaciones: $" + String.format("%.2f", prest));
            totalPrestaciones += prest;
            System.out.println("-------------------");
        }

        System.out.println("TOTAL PRESTACIONES SOCIALES: $" + String.format("%.2f", totalPrestaciones));
    }
}