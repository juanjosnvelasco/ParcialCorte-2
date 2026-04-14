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
import javax.swing.*;
import java.awt.*;

public class FormularioPrincipal extends JFrame {

    private ControladorColegio controlador;

    private JTextField txtNombre, txtDireccion, txtTelefono, txtFecha;
    private JTextField txtCedula, txtArea, txtSalarioHora, txtHorasMes;
    private JTextField txtNombreEst, txtDireccionEst, txtTelefonoEst;
    private JTextField txtFechaEst, txtCodigoEst, txtGrado;
    private JButton btnAgregarProfesor, btnAgregarEstudiante;
    private JButton btnListarProfesores, btnListarEstudiantes;
    private JTextArea txtAreaMensajes;

    public FormularioPrincipal(ControladorColegio controlador) {
        this.controlador = controlador;
        initComponents();
        this.setTitle("Registro Colegio - MVC");
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initComponents() {
    setLayout(null);
    setSize(700, 600);

    // ── PROFESOR ──
    JLabel lblTitProf = new JLabel("=== PROFESOR ===");
    lblTitProf.setBounds(20, 10, 200, 20);
    add(lblTitProf);

    addLabel("Nombre:",       20,  40); txtNombre      = addField(130,  40);
    addLabel("Dirección:",    20,  70); txtDireccion   = addField(130,  70);
    addLabel("Teléfono:",     20, 100); txtTelefono    = addField(130, 100);
    addLabel("Fecha Nac:",    20, 130); txtFecha       = addField(130, 130);
    addLabel("Cédula:",       20, 160); txtCedula      = addField(130, 160);
    addLabel("Área:",         20, 190); txtArea        = addField(130, 190);
    addLabel("Salario/Hora:", 20, 220); txtSalarioHora = addField(130, 220);
    addLabel("Horas/Mes:",    20, 250); txtHorasMes    = addField(130, 250);

    btnAgregarProfesor = new JButton("Agregar Profesor");
    btnAgregarProfesor.setBounds(20, 285, 150, 30);
    add(btnAgregarProfesor);

    btnListarProfesores = new JButton("Listar Profesores");
    btnListarProfesores.setBounds(180, 285, 150, 30);
    add(btnListarProfesores);

    // ── ESTUDIANTE ──
    JLabel lblTitEst = new JLabel("=== ESTUDIANTE ===");
    lblTitEst.setBounds(370, 10, 200, 20);
    add(lblTitEst);

    addLabel("Nombre:",    370,  40); txtNombreEst    = addField(470,  40);
    addLabel("Dirección:", 370,  70); txtDireccionEst = addField(470,  70);
    addLabel("Teléfono:",  370, 100); txtTelefonoEst  = addField(470, 100);
    addLabel("Fecha Nac:", 370, 130); txtFechaEst     = addField(470, 130);
    addLabel("Código:",    370, 160); txtCodigoEst    = addField(470, 160);
    addLabel("Grado:",     370, 190); txtGrado        = addField(470, 190);

    btnAgregarEstudiante = new JButton("Agregar Estudiante");
    btnAgregarEstudiante.setBounds(370, 225, 160, 30);
    add(btnAgregarEstudiante);

    btnListarEstudiantes = new JButton("Listar Estudiantes");
    btnListarEstudiantes.setBounds(540, 225, 140, 30);
    add(btnListarEstudiantes);

    // ── Área de mensajes ──
    txtAreaMensajes = new JTextArea();
    txtAreaMensajes.setEditable(false);
    JScrollPane scroll = new JScrollPane(txtAreaMensajes);
    scroll.setBounds(20, 330, 650, 220);
    add(scroll);

    // ── Eventos ──
    btnAgregarProfesor.addActionListener(e -> agregarProfesor());
    btnListarProfesores.addActionListener(e -> listarProfesores());
    btnAgregarEstudiante.addActionListener(e -> agregarEstudiante());
    btnListarEstudiantes.addActionListener(e -> listarEstudiantes());
}
    private void addLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(x, y, 100, 20);
        add(lbl);
    }

    private JTextField addField(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 150, 25);
        add(txt);
        return txt;
    }

    private void agregarProfesor() {
        try {
            String nombre    = txtNombre.getText().trim();
            String direccion = txtDireccion.getText().trim();
            String telefono  = txtTelefono.getText().trim();
            String fecha     = txtFecha.getText().trim();
            String cedula    = txtCedula.getText().trim();
            String area      = txtArea.getText().trim();
            double salario   = Double.parseDouble(txtSalarioHora.getText().trim());
            int horas        = Integer.parseInt(txtHorasMes.getText().trim());
            controlador.agregarProfesor(nombre, direccion, telefono, fecha, cedula, area, salario, horas);
            limpiarCamposProfesor();
            txtAreaMensajes.append("✓ Profesor agregado correctamente\n");
        } catch (Exception e) {
            txtAreaMensajes.append("✗ Error: verifique los datos del profesor\n");
        }
    }

    private void agregarEstudiante() {
        try {
            String nombre    = txtNombreEst.getText().trim();
            String direccion = txtDireccionEst.getText().trim();
            String telefono  = txtTelefonoEst.getText().trim();
            String fecha     = txtFechaEst.getText().trim();
            String codigo    = txtCodigoEst.getText().trim();
            String grado     = txtGrado.getText().trim();
            controlador.agregarEstudiante(nombre, direccion, telefono, fecha, codigo, grado);
            limpiarCamposEstudiante();
            txtAreaMensajes.append("✓ Estudiante agregado correctamente\n");
        } catch (Exception e) {
            txtAreaMensajes.append("✗ Error: verifique los datos del estudiante\n");
        }
    }

    private void listarProfesores() {
        controlador.mostrarProfesoresPorSalario();
    }

    private void listarEstudiantes() {
        controlador.mostrarListaEstudiantes();
    }

    private void limpiarCamposProfesor() {
        txtNombre.setText(""); txtDireccion.setText("");
        txtTelefono.setText(""); txtFecha.setText("");
        txtCedula.setText(""); txtArea.setText("");
        txtSalarioHora.setText(""); txtHorasMes.setText("");
    }

    private void limpiarCamposEstudiante() {
        txtNombreEst.setText(""); txtDireccionEst.setText("");
        txtTelefonoEst.setText(""); txtFechaEst.setText("");
        txtCodigoEst.setText(""); txtGrado.setText("");
    }

    public void mostrarMensaje(String mensaje) {
        txtAreaMensajes.append(mensaje);
    }
}