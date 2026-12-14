/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import java.util. ArrayList;
import model.Guia;
import model.Registrable;
import model. Vehiculo;
import model.AsignacionGuia;
/**
 *
 * @author Catalina García Santana
 */
public class GestorRegistro {
    private ArrayList<Registrable> registros;
    
    public GestorRegistro() {
        this.registros = new ArrayList<>();
    }
    
    public void agregar(Registrable item) {
        registros.add(item);
    }
    
    public String generarResumen() {
        StringBuilder sb = new StringBuilder("=== RESUMEN DE REGISTROS ===\n\n");
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantAsignaciones = 0;
        for (Registrable item : registros) {
            sb.append(item.mostrarResumen()).append("\n");
    
            if (item instanceof Guia) {
                cantGuias++;
                Guia g = (Guia) item;
                sb.append(" -> Especialidad: ").append(g.getEspecialidad()).append("\n\n");
            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
                Vehiculo v = (Vehiculo) item;
                String tipo = (v.getCapacidad() >= 15) ? "Minibús grupal" : "Transporte privado";
                sb.append("   -> Categoría: ").append(tipo).append("\n\n");
            }
              else if (item instanceof AsignacionGuia) {
                cantAsignaciones++;
                AsignacionGuia a = (AsignacionGuia) item;
                sb.append(" -> Asignado a sector: ").append(a.getSector()).append("\n\n");
            }
           
        }
            sb.append("Total Guías: ").append(cantGuias)
              .append(" | Total Vehículos: ").append(cantVehiculos);
            sb.append(" | Total Asignaciones: ").append(cantAsignaciones);

       return sb.toString();
   }
}
