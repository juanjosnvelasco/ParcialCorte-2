/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author juanc
 */

import controlador.ControladorColegio;

public class FormularioPrincipal extends javax.swing.JFrame {

    private ControladorColegio controlador;

    public FormularioPrincipal(ControladorColegio controlador) {
        this.controlador = controlador;
        initComponents();
        this.setTitle("Sistema Colegio - Registro MVC");
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

    private void btnAgregarProfesorActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String nombre = txtNombre.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String fecha = txtFecha.getText().trim();
            String cedula = txtCedula.getText().trim();
            String area = txtArea.getText().trim();
            double salarioHora = Double.parseDouble(txtSalarioHora.getText().trim());
            int horasMes = Integer.parseInt(txtHorasMes.getText().trim());

            controlador.agregarProfesor(nombre, direccion, telefono, fecha, cedula, area, salarioHora, horasMes);
            
            limpiarCamposProfesor();
            txtAreaMensajes.append("✓ Profesor agregado correctamente\n");
        } catch (Exception e) {
            txtAreaMensajes.append("✗ Error al agregar el profesor\n");
        }
    }

    private void btnAgregarEstudianteActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String nombre = txtNombreEst.getText().trim();
            String direccion = txtDireccionEst.getText().trim();
            String telefono = txtTelefonoEst.getText().trim();
            String fecha = txtFechaEst.getText().trim();
            String codigo = txtCodigoEst.getText().trim();
            String grado = txtGrado.getText().trim();

            controlador.agregarEstudiante(nombre, direccion, telefono, fecha, codigo, grado);
            
            limpiarCamposEstudiante();
            txtAreaMensajes.append("✓ Estudiante agregado correctamente\n");
        } catch (Exception e) {
            txtAreaMensajes.append("✗ Error al agregar el estudiante\n");
        }
    }

    private void btnListarEstudiantesActionPerformed(java.awt.event.ActionEvent evt) {
        txtAreaMensajes.append("\n--- LISTA DE ESTUDIANTES ---\n");
        controlador.mostrarListaEstudiantes();
    }

    private void btnListarProfesoresActionPerformed(java.awt.event.ActionEvent evt) {
        txtAreaMensajes.append("\n--- PROFESORES POR SALARIO (Mayor a Menor) ---\n");
        controlador.mostrarProfesoresPorSalario();
    }

    private void limpiarCamposProfesor() {
        txtNombre.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtFecha.setText("");
        txtCedula.setText("");
        txtArea.setText("");
        txtSalarioHora.setText("");
        txtHorasMes.setText("");
    }

    private void limpiarCamposEstudiante() {
        txtNombreEst.setText("");
        txtDireccionEst.setText("");
        txtTelefonoEst.setText("");
        txtFechaEst.setText("");
        txtCodigoEst.setText("");
        txtGrado.setText("");
    }

    public void mostrarMensaje(String mensaje) {
        txtAreaMensajes.append(mensaje + "\n");
    }

    
    @SuppressWarnings("unchecked")
    private void initComponents() {
        
    }

    
    private javax.swing.JButton btnAgregarEstudiante;
    private javax.swing.JButton btnAgregarProfesor;
    private javax.swing.JButton btnListarEstudiantes;
    private javax.swing.JButton btnListarProfesores;

    
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;

    
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtArea;
    private javax.swing.JTextField txtSalarioHora;
    private javax.swing.JTextField txtHorasMes;

    
    private javax.swing.JTextField txtNombreEst;
    private javax.swing.JTextField txtDireccionEst;
    private javax.swing.JTextField txtTelefonoEst;
    private javax.swing.JTextField txtFechaEst;
    private javax.swing.JTextField txtCodigoEst;
    private javax.swing.JTextField txtGrado;

    
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtAreaMensajes;

    
}