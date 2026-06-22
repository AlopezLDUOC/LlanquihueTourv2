
package com.LlanquihueTourM.model;

import com.LlanquihueTourM.util.DatoInvalidoException;
import com.LlanquihueTourM.util.Validador;

/** 
 * Representa un empleado de la agencia llanquihue tour.
 * La clase hereda atributos de  la clase persona y agrega info específica relacionada con el trabajo 
 * que desempeña, en este caso el nombre del cargo y el sueldo.
 * @author Wari
 */
public class Empleado extends Persona {
        private String cargo;
        private double sueldo;

        /**
         * Constructor de la clase Empleado
         * 
         * @param rut rut de la persona
         * @param nombre nombre de la persona
         * @param telefono telefono de la persona
         * @param direccion dirección de la persona
         * @param cargo cargo que tiene en la agencia
         * @param sueldo sueldo del empleado
         */
    public Empleado(String rut, String nombre,
                int telefono, Direccion direccion,
                String cargo, double sueldo)
                throws DatoInvalidoException {

    super(rut, nombre, telefono, direccion);

    this.cargo = cargo;
    setSueldo(sueldo);
}

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo)
        throws DatoInvalidoException {

    if (Validador.validarSueldo(sueldo)) {
        this.sueldo = sueldo;
    } else {
        throw new DatoInvalidoException(
                "Sueldo inválido");
    }
}

    
      /**Retorna una representacion legible de la info del empleado
     * 
     * @return informacion de cargo y sueldo en formato de texto
     */
    @Override
    public String toString() {
        return super.toString() + 
                "\nCargo: " + cargo +
                "\nSueldo: " + sueldo;
        
    }
        
        
    }
    
