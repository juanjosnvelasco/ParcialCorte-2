/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import modelo.GestionColegio;
import modelo.Profesor;
import modelo.Estudiante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author juanc
 */


public class TestIntegrado {

    private GestionColegio gestion;
    private Profesor profesor1;
    private Profesor profesor2;
    private Estudiante estudiante1;

    @BeforeEach
    public void setUp() {
        gestion = new GestionColegio();

        profesor1 = new Profesor("Carlos", "Calle 1", "111", "01/01/1985",
                                  "111111", "Física", 30.0, 100);
        profesor2 = new Profesor("Ana", "Calle 2", "222", "01/01/1990",
                                  "222222", "Química", 20.0, 80);
        estudiante1 = new Estudiante("Luis", "Calle 3", "333", "01/01/2005",
                                      "EST001", "9°");

        gestion.agregarProfesor(profesor1);
        gestion.agregarProfesor(profesor2);
        gestion.agregarEstudiante(estudiante1);
    }

    @Test
    public void testAgregarYListarEstudiantes() {
        String resultado = gestion.listarEstudiantes();
        assertTrue(resultado.contains("Luis"));
        assertTrue(resultado.contains("EST001"));
        assertTrue(resultado.contains("9°"));
    }

    @Test
    public void testListarProfesoresOrdenadosPorSalario() {
        String resultado = gestion.listarProfesoresPorSalario();
        // Carlos gana más (30*100=3000) que Ana (20*80=1600)
        // Carlos debe aparecer primero
        int posCarlos = resultado.indexOf("Carlos");
        int posAna = resultado.indexOf("Ana");
        assertTrue(posCarlos < posAna, "Carlos debe aparecer antes que Ana");
    }

    @Test
    public void testListarProfesoresContienePrestaciones() {
        String resultado = gestion.listarProfesoresPorSalario();
        assertTrue(resultado.contains("Prestaciones"));
        assertTrue(resultado.contains("TOTAL"));
    }

    @Test
    public void testListaSinDatos() {
        GestionColegio vacia = new GestionColegio();
        assertTrue(vacia.listarEstudiantes().contains("No hay estudiantes"));
        assertTrue(vacia.listarProfesoresPorSalario().contains("No hay profesores"));
    }

    @Test
    public void testTotalPrestaciones() {
        double totalEsperado = profesor1.calcularPrestaciones() +
                               profesor2.calcularPrestaciones();
        String resultado = gestion.listarProfesoresPorSalario();
        assertTrue(resultado.contains(String.format("%.2f", totalEsperado)));
    }
}