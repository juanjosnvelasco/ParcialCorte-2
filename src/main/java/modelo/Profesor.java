/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author juanc
 */
public class Profesor extends persona {
    private String cedula;
    private String area;
    private double salarioHora;
    private int horasMes;

    
    public Profesor(String nombre, String direccion, String telefono, String fechaNacimiento,
                    String cedula, String area, double salarioHora, int horasMes) {
        super(nombre, direccion, telefono, fechaNacimiento);
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasMes = horasMes;
    }

    
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public double getSalarioHora() { return salarioHora; }
    public void setSalarioHora(double salarioHora) { this.salarioHora = salarioHora; }

    public int getHorasMes() { return horasMes; }
    public void setHorasMes(int horasMes) { this.horasMes = horasMes; }

    
    public double calcularPago() {
        return salarioHora * horasMes;
    }

    public double calcularPago(boolean incluirPreparacion) {
        double base = calcularPago();
        if (incluirPreparacion) {
            return base + (base * 0.30);
        }
        return base;
    } 
    public double calcularPrestaciones() {
    return calcularPago(true) * 0.19;
}

@Override
public String mostrarInfo() {
    return super.mostrarInfo() + "\n" +
           "Cédula: " + cedula + "\n" +
           "Área: " + area + "\n" +
           "Salario/Hora: $" + String.format("%.2f", salarioHora) + "\n" +
           "Horas/Mes: " + horasMes + "\n" +
           "Salario Base: $" + String.format("%.2f", calcularPago(false)) + "\n" +
           "Salario + Preparación (30%): $" + String.format("%.2f", calcularPago(true)) + "\n" +
           "Prestaciones (19%): $" + String.format("%.2f", calcularPrestaciones());
 }
}