/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
/**
 *
 * @author JuanA
 */
public class LogicaDima {
    private ArrayList<Equipo> equipos;

    public LogicaDima() {
        equipos = new ArrayList<>();
    }

    public void agregarEquipo(Equipo e) {
        equipos.add(e);
    }

    
    public void mostrarEquipos() {
        System.out.println("=== LISTA DE EQUIPOS ===");
        for (Equipo e : equipos) {
            System.out.println(e.getInfo());
        }
    }

    public void mostrarMayorPuntaje() {
        int max = 0;

        for (Equipo e : equipos) {
            if (e.calcularPuntos() > max) {
                max = e.calcularPuntos();
            }
        }

        System.out.println("Mayor puntaje: " + max);
    }

    public void buscarEquipo(String nombre) {
        for (Equipo e : equipos) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println(e.getInfo());
                return;
            }
        }
        System.out.println("Equipo no encontrado.");
    }

    public void equiposConMayorPuntaje() {
        int max = 0;
        int contador = 0;

        for (Equipo e : equipos) {
            if (e.calcularPuntos() > max) {
                max = e.calcularPuntos();
            }
        }

        for (Equipo e : equipos) {
            if (e.calcularPuntos() == max) {
                contador++;
                System.out.println("Equipo con mayor puntaje: " + e.getNombre());
            }
        }

        System.out.println("Cantidad: " + contador);
    }
}
