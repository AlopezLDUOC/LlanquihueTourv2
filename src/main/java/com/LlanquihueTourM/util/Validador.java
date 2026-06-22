/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.LlanquihueTourM.util;
/**
 * Clase de utilidad usada para validar datos ingresados al sistema.
 * 
 * Cada método retorna true cuando el dato cumple las condiciones definidas, y 
 * devuelve false en caso contrario.
 */

public class Validador {
    public static boolean validarSueldo(double sueldo){
        return sueldo>0 ;    
    }
    
    public static boolean validarNombre(String nombre){
        return nombre != null && !nombre.trim().isEmpty();  
    }
    
    public static boolean validarNumeroDireccion (int numero){
        return numero > 0 && numero <=10000;
   }
 
     public static boolean validarTelefono(int telefono) {
         return telefono >= 100000000 && telefono <=999999999;   
     }
     
     public static boolean validarRut (String rut){
         return rut.matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[0-9kK]");
         
     }

}

