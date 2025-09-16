/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad2Taller9 {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: Persona y Empleado ===");
        
        // Crear instancia de Persona
        Persona persona = new Persona("Juan Pérez", 30);
        System.out.println("Detalles de Persona:");
        persona.mostrarDetalles();
        
        System.out.println();
        
        // Crear instancia de Empleado
        Empleado empleado = new Empleado("María García", 28, "Recursos Humanos");
        System.out.println("Detalles de Empleado:");
        empleado.mostrarDetalles();
        
        System.out.println("\n=== EJERCICIO 2: Animal y Pez ===");
        
        // Crear instancia de Animal
        Animal animal = new Animal("Mamífero");
        System.out.println("Información de Animal:");
        animal.mostrarEspecie();
        
        System.out.println();
        
        // Crear instancia de Pez
        Pez pez = new Pez("Salmón", "Dulce");
        System.out.println("Información de Pez:");
        pez.mostrarInformacion();
        
        System.out.println("\n=== EJERCICIO 3: Demostración de errores ===");
        
        // Demostrar acceso a atributos protegidos vs privados
        ClaseDerivada derivada = new ClaseDerivada();
        System.out.println("Acceso desde clase derivada:");
        derivada.intentarAccesoPrivado();
        
        System.out.println("\n=== EXPLICACIÓN DE ERRORES ===");
        System.out.println("1. Error con super en clase independiente:");
        System.out.println("   - super solo puede usarse en clases que heredan de otra");
        System.out.println("   - Una clase que no extiende otra no tiene clase padre");
        
        System.out.println("\n2. Error con atributos privados:");
        System.out.println("   - Los atributos privados no son accesibles desde clases derivadas");
        System.out.println("   - super no puede acceder a miembros privados de la clase padre");
        System.out.println("   - Solo se puede acceder a miembros protected y public");
    }
}
