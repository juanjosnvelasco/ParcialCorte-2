/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */
public class Estudiante  extends persona {
    private String codigoEstudiante;
    private String grado;

    public Estudiante(String nombre, String direccion, String telefono, String fechaNacimiento,
                      String codigoEstudiante, String grado) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.codigoEstudiante = codigoEstudiante;
        this.grado = grado;
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public void setCodigoEstudiante(String codigoEstudiante) { this.codigoEstudiante = codigoEstudiante; }

    public String getGrado() { return grado; }
    public void setGrado(String grado) { this.grado = grado; }

    @Override
public String mostrarInfo() {
    return "Nombre: " + getNombre() + "\n" +
           "Dirección: " + getDireccion() + "\n" +
           "Teléfono: " + getTelefono() + "\n" +
           "Fecha: " + getFechaNacimiento() + "\n" +
           "Código: " + codigoEstudiante + "\n" +
           "Grado: " + grado;
 }
}