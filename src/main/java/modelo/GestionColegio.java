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
    
    public String listarEstudiantes() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== LISTA DE ESTUDIANTES =====\n");
        
        if (estudiantes.isEmpty()) {
            sb.append("No hay estudiantes registrados.\n");
            return sb.toString();
        }
        
        for (Estudiante e : estudiantes) {
            sb.append(e.mostrarInfo()).append("\n");
            sb.append("-------------------\n");
        }
        return sb.toString();
    }
    
    public String listarProfesoresPorSalario() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== PROFESORES POR SALARIO (Mayor a Menor) =====\n");
        
        if (profesores.isEmpty()) {
            sb.append("No hay profesores registrados.\n");
            return sb.toString();
        }
        
        Collections.sort(profesores, (p1, p2) -> 
            Double.compare(p2.calcularPago(true), p1.calcularPago(true)));
        
        double totalPrestaciones = 0;
        
        for (Profesor p : profesores) {
            sb.append(p.mostrarInfo()).append("\n");
            double prest = p.calcularPrestaciones();
            sb.append("Prestaciones: $").append(String.format("%.2f", prest)).append("\n");
            totalPrestaciones += prest;
            sb.append("-------------------\n");
        }
        
        sb.append("TOTAL PRESTACIONES SOCIALES: $")
          .append(String.format("%.2f", totalPrestaciones)).append("\n");
        
        return sb.toString();
    }
}