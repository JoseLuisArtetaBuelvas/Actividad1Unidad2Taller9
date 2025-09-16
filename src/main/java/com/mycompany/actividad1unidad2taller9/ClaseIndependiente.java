/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class ClaseIndependiente {
    private String atributo;
    
    public ClaseIndependiente(String atributo) {
        this.atributo = atributo;
    }
    
    public void metodoIncorrecto() {
        // ESTO CAUSARÁ ERROR DE COMPILACIÓN:
        // super.toString(); // Error: no hay clase padre
        
        // En su lugar, usamos:
        System.out.println("Método de clase independiente: " + atributo);
    }
}
