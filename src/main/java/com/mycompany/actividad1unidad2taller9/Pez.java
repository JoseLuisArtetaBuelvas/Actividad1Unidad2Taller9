/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class Pez extends Animal{
    private String tipoDeAgua;
    
    // Constructor
    public Pez(String especie, String tipoDeAgua) {
        super(especie); // Invoca el constructor de la clase base
        this.tipoDeAgua = tipoDeAgua;
    }
    
    // Método que utiliza super para invocar método de la clase base
    public void mostrarInformacion() {
        super.mostrarEspecie(); // Invoca el método de la clase base
        System.out.println("Tipo de agua: " + tipoDeAgua);
    }
    
    // Getter para tipo de agua
    public String getTipoDeAgua() {
        return tipoDeAgua;
    }
}
