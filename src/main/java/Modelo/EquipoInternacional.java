/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author JuanA
 */
public class EquipoInternacional  extends Equipo {
    private String pais;

    public EquipoInternacional(String nombre, int pg, int pe, int pp, String pais) {
        super(nombre, pg, pe, pp);
        this.pais = pais;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("País: " + pais);
    }
}

