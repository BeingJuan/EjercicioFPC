/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Modelo;

/**
 *
 * @author JuanA
 */
public class Equipo {
    protected String nombre;
    protected int pg, pe, pp, pj;

    public Equipo(String nombre, int pg, int pe, int pp) {
        this.nombre = nombre;
        this.pg = pg;
        this.pe = pe;
        this.pp = pp;
        this.pj = pg + pe + pp;
    }

    public int calcularPuntos() {
        return (pg * 3) + (pe * 1);
    }

    public String getNombre() {
        return nombre;
    }

    
    public void mostrarInfo() {
        System.out.println("Equipo: " + nombre);
        System.out.println("PG: " + pg + ", PE: " + pe + ", PP: " + pp + ", PJ: " + pj);
        System.out.println("Puntos: " + calcularPuntos());
    }
     public String getInfo() {
        return "Equipo: " + nombre +
               " | PG: " + pg +
               " | PE: " + pe +
               " | PP: " + pp +
               " | PJ: " + pj +
               " | Puntos: " + calcularPuntos();
     }
}



