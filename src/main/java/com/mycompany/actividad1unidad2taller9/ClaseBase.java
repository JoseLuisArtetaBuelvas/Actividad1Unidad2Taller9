/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad2taller9;

/**
 *
 * @author Zaduke
 */
public class ClaseBase {
    private String atributoPrivado = "Privado"; // Atributo privado
    protected String atributoProtegido = "Protegido"; // Atributo protegido
    
    public void mostrarPrivado() {
        System.out.println("Atributo privado: " + atributoPrivado);
    }
}
