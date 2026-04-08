/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;
/**
 *
 * @author JuanA
 */
public class Main {
    public static void main(String[] args) {

        LogicaDima liga = new LogicaDima();

        liga.agregarEquipo(new Equipo("America", 5, 2, 1));
        liga.agregarEquipo(new Equipo("Cali", 4, 3, 1));
        liga.agregarEquipo(new Equipo("Nacional", 5, 2, 1));

        
        liga.agregarEquipo(new EquipoInternacional("Boca", 6, 1, 1, "Argentina"));

        liga.mostrarMayorPuntaje();

        System.out.println("\nBuscar equipo:");
        liga.buscarEquipo("Cali");

        System.out.println("\nEquipos con mayor puntaje:");
        liga.equiposConMayorPuntaje();
    }
}

