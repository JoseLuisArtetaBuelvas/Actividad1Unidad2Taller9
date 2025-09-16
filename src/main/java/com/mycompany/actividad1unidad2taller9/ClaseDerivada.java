/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class ClaseDerivada extends ClaseBase{
        public void intentarAccesoPrivado() {
        // ESTO CAUSARÁ ERROR DE COMPILACIÓN:
        // System.out.println(super.atributoPrivado); // Error: no se puede acceder
        
        // ESTO SÍ FUNCIONA:
        System.out.println("Acceso a protegido: " + super.atributoProtegido);
        
        // Para acceder al privado, debemos usar un método público:
        super.mostrarPrivado();
    }
}
