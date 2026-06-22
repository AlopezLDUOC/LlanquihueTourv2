
package com.LlanquihueTourM.model;

import com.LlanquihueTourM.util.DatoInvalidoException;
import com.LlanquihueTourM.util.Validador;

/**
Esta clase representa una dirección asociada a una persona dentro del sistema,
* almacena información relacionada con la ubicación de una persona
* incluyendo calle, número, ciudad y región.
Se utiliza mediante composición dentro de la clase Persona.
 */

public class Direccion {
    private String calle;
    private String ciudad;
    private int numero;
    private String region;
    
    /**
     * Construye una direccion nueva
     * @param calle nombre de la calle
     * @param ciudad nombre de la ciudad
     * @param numero número de la casa
     * @param region  nombre de la región
     */

   public Direccion(String calle, String ciudad,
                 int numero, String region)
                 throws DatoInvalidoException {

    this.calle = calle;
    this.ciudad = ciudad;
    setNumero(numero);
    this.region = region;
}

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero)
        throws DatoInvalidoException {

    if (Validador.validarNumeroDireccion(numero)) {
        this.numero = numero;
    } else {
        throw new DatoInvalidoException(
                "Número de dirección inválido");
    }
}
    
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    
    
    /**Retorna una representacion legible de la dirección
     * 
     * @return dirección completa en formato de texto
     */
    @Override
    public String toString() {
        return calle + " , " + numero + ", " + ciudad + ", " + region;
    }
    
}
