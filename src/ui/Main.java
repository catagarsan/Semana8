/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;
import data.GestorRegistro;
import javax.swing.JOptionPane;
import model.Guia;
import model.Vehiculo;
import model.AsignacionGuia;
/**
 *
 * @author Catalina García Santana
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       GestorRegistro gestor = new GestorRegistro();

        // 1. Ingreso de datos para un Guía mediante GUI
        String nombreGuia = JOptionPane.showInputDialog(null, "Ingrese nombre del Guía:", "Registro de Guía", JOptionPane.QUESTION_MESSAGE);
        String especialidad = JOptionPane.showInputDialog(null, "Ingrese especialidad del Guía:", "Registro de Guía", JOptionPane.QUESTION_MESSAGE);

        if (nombreGuia != null && especialidad != null) {
            gestor.agregar(new Guia(nombreGuia, especialidad));
        }

        // 2. Ingreso de datos para un Vehículo mediante GUI
        String modelo = JOptionPane.showInputDialog(null, "Ingrese modelo del Vehículo:", "Registro de Vehículo", JOptionPane.QUESTION_MESSAGE);
        String capTexto = JOptionPane.showInputDialog(null, "Ingrese capacidad de pasajeros:", "Registro de Vehículo", JOptionPane.QUESTION_MESSAGE);

        if (modelo != null && capTexto != null) {
            try {
                int capacidad = Integer.parseInt(capTexto.trim());
                gestor.agregar(new Vehiculo(modelo, capacidad));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Capacidad inválida; no se registró el vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        }
        
        // 3. Ingreso de datos para Asignación de Guía mediante GUI
        String sectorAsig = JOptionPane.showInputDialog(null, "Ingrese el Sector asignado (ej. Frutillar):", "Asignación de Sector", JOptionPane.QUESTION_MESSAGE);

        if (sectorAsig != null) {
            gestor.agregar(new AsignacionGuia(sectorAsig));
        }

        // 4. Visualización del resumen completo en cuadro de diálogo
        JOptionPane.showMessageDialog(null, gestor.generarResumen(), "Llanquihue Tour - Resumen", JOptionPane.INFORMATION_MESSAGE);

    }
}
