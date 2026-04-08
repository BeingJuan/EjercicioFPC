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

        liga.agregarEquipo(new Equipo("America de Cali", 5, 2, 1));
        liga.agregarEquipo(new Equipo("Deportivo Cali", 4, 3, 1));
        liga.agregarEquipo(new Equipo("Atletico Nacional", 5, 2, 1));

        
        liga.mostrarEquipos();

        System.out.println("\n--- Mayor puntaje ---");
        liga.mostrarMayorPuntaje();

        System.out.println("\n--- Buscar equipo ---");
        liga.buscarEquipo("Cali");

        System.out.println("\n--- Equipos con mayor puntaje ---");
        liga.equiposConMayorPuntaje();
    }
}


