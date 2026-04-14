/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author juanc
 */

import modelo.GestionColegio;
import modelo.Profesor;
import modelo.Estudiante;
import vista.FormularioPrincipal;

public class ControladorColegio {
    
    private GestionColegio modelo;
    private FormularioPrincipal vista;
    
    public ControladorColegio() {
        this.modelo = new GestionColegio();
        this.vista = new FormularioPrincipal(this);  
        vista.setVisible(true);
    }
    
    public void agregarProfesor(String nombre, String direccion, String telefono, String fecha,
                                String cedula, String area, double salarioHora, int horasMes) {
        Profesor p = new Profesor(nombre, direccion, telefono, fecha, cedula, area, salarioHora, horasMes);
        modelo.agregarProfesor(p);
    }
    
    public void agregarEstudiante(String nombre, String direccion, String telefono, String fecha,
                                  String codigo, String grado) {
        Estudiante e = new Estudiante(nombre, direccion, telefono, fecha, codigo, grado);
        modelo.agregarEstudiante(e);
    }
    
    public void mostrarListaEstudiantes() {
        String resultado = modelo.listarEstudiantes();  
        vista.mostrarMensaje(resultado);                
    }
    
    public void mostrarProfesoresPorSalario() {
        String resultado = modelo.listarProfesoresPorSalario();  
        vista.mostrarMensaje(resultado);                         
    }
}