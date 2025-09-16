/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class Empleado extends Persona{
    private String departamento;
    
    // Constructor
    public Empleado(String nombre, int edad, String departamento) {
        super(nombre, edad); // Llama al constructor de la clase padre
        this.departamento = departamento;
    }
    
    // Sobrescribir el método mostrarDetalles
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Llama al método de la clase padre
        System.out.println("Departamento: " + departamento);
    }
}
