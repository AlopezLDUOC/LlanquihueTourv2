
package com.LlanquihueTourM.model;

import com.LlanquihueTourM.util.DatoInvalidoException;
import com.LlanquihueTourM.util.Validador;

/**
 *Esta clase representa a una persona vinculada a la agencia,
 * sirve como base para la persona empleado y
 * almacena datos como rut nombre teléfono y dirección.
 * La dirección se implementa mediante composición
 */
public class Persona {
    private String rut;
    private String nombre;
    private int telefono;
    private Direccion direccion;
/**
 * Constructor de la clase Persona
 * @param rut rut de la persona
 * @param nombre nombre de la persona
 * @param telefono teléfono de la persona
 * @param direccion dirección del domicilio de la persona
 */
    public Persona(String rut, String nombre, int telefono, Direccion direccion) 
            throws DatoInvalidoException {
        
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getRut() {
        return rut;
    }

   public void setRut(String rut) throws DatoInvalidoException {
    if (Validador.validarRut(rut)) {
        this.rut = rut;
    } else {
        throw new DatoInvalidoException("Rut inválido");
    }
}

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
    if (Validador.validarNombre(nombre)) {
        this.nombre = nombre;
    } else {
        throw new DatoInvalidoException("Nombre inválido");
    }
}
    
    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) throws DatoInvalidoException {
    if (Validador.validarTelefono(telefono)) {
        this.telefono = telefono;
    } else {
        throw new DatoInvalidoException("Teléfono inválido");
    }
}
    
    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
    
    
      /**Retorna una representacion legible de la informacion de la persona
     * 
     * @return informacion de la persona en formato de texto
     */
    
    @Override
    public String toString() {
        return "Rut: " + rut + 
                "\nNombre: " + nombre +
                "\nTelefono: " + telefono + 
                "\nDireccion: " + direccion;
        
    }
}
