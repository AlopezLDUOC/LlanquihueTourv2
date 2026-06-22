package com.LlanquihueTourM.service;

import com.LlanquihueTourM.model.Direccion;
import com.LlanquihueTourM.model.Empleado;
import com.LlanquihueTourM.util.DatoInvalidoException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase de servicio encargada de gestionar la colección de empleados
 * (guías, operadores, proovedores, etc) de la agencia Llanquihue Tour.
 *
 * Permite cargar los datos desde un archivo .csv, almacenarlos en una
 * estructura dinámica (ArrayList), recorrerlos y realizar búsquedas de datos.
 *
 * @author Wari
 */
public class PersonaService {

    private ArrayList<Empleado> empleados;

    public PersonaService() {
        this.empleados = new ArrayList<>();
    }

    /**
     * Retorna la colección completa de empleados cargados.
     *
     * @return lista de empleados
     */
    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    /**
     * ####### EN PROGRESO #########
     * Agregar un empleado a la colección.
     *
     * @param empleado empleado a agregar
     
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }
*/
    
    
    
    
    /**
     * Carga empleados desde un archivo .csv y los agrega a la colección.
     * Formato esperado de cada línea:
     * rut,nombre,telefono,calle,numero,ciudad,region,cargo,sueldo
     * Separado por comas  ( , )
     *
     * La primera línea como entrega el formato en que deben venir los datos, se omite.
     * Las líneas con datos inválidos se informan por consola y se
     * descartan, sin detener la carga del resto del archivo.
     *
     * @param rutaArchivo ruta del archivo .csv a leer
     */
    public void cargarDesdeCSV(String rutaArchivo) {
        String linea;
        boolean primeraLinea = true;
        int contadorCargados = 0;
        int contadorErrores = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            while ((linea = br.readLine()) != null) {

                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(",");

                if (datos.length < 9) {
                    System.out.println("Línea con formato incompleto, se omite: " + linea);
                    contadorErrores++;
                    continue;
                }

                try {
                    String rut = formatearRut(datos[0].trim());
                    String nombre = datos[1].trim();
                    int telefono = Integer.parseInt(datos[2].trim());
                    String calle = datos[3].trim();
                    int numero = Integer.parseInt(datos[4].trim());
                    String ciudad = datos[5].trim();
                    String region = datos[6].trim();
                    String cargo = datos[7].trim();
                    double sueldo = Double.parseDouble(datos[8].trim());

                    Direccion direccion = new Direccion(calle, ciudad, numero, region);
                    Empleado empleado = new Empleado(rut, nombre, telefono, direccion, cargo, sueldo);

                    empleados.add(empleado);
                    contadorCargados++;

                } catch (DatoInvalidoException e) {
                    System.out.println("Dato inválido en línea (" + e.getMessage() + "): " + linea);
                    contadorErrores++;
                } catch (NumberFormatException e) {
                    System.out.println("Error de formato numérico en línea: " + linea);
                    contadorErrores++;
                }
            }

            System.out.println("Carga finalizada. Empleados cargados: " + contadorCargados
                    + " | Líneas con error: " + contadorErrores);

        } catch (IOException e) {
            System.out.println("Error al leer el archivo '" + rutaArchivo + "': " + e.getMessage());
        }
    }

    /**
     * Este campo da formato de rut chileno al dato ingresado, con puntos o sin puntos y lo formatea a
     * 11.111.111-1
     * Si el texto no tiene el formato esperado (cuerpo numérico + guion
     * + dígito verificador), se retorna sin cambios y la validación
     * posterior en {@code Validador.validarRut()} se encargará de
     * rechazarlo.
     *
     * @param rutOriginal rut tal como viene desde el archivo o el usuario
     * @return rut formateado con puntos, o el original si no se pudo formatear
     */
    
    
    private String formatearRut(String rutOriginal) {
        String limpio = rutOriginal.replace(".", "").trim();

        if (!limpio.matches("\\d{7,8}-[0-9kK]")) {
            return rutOriginal;
        }

        String[] partes = limpio.split("-");
        String cuerpo = partes[0];
        String dv = partes[1];

        StringBuilder conPuntos = new StringBuilder();
        int contador = 0;

        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            conPuntos.insert(0, cuerpo.charAt(i));
            contador++;
            if (contador % 3 == 0 && i != 0) {
                conPuntos.insert(0, ".");
            }
        }

        return conPuntos + "-" + dv;
    }

    /**
     * Busca un empleado por su rut. La comparación ignora los puntos,
     * por lo que el rut puede ingresarse con o sin ellos, pero el guión debe incluirse
     *
     * @param rut rut a buscar
     * @return el empleado encontrado, o null si no existe en la colección
     */
    public Empleado buscarPorRut(String rut) {
        String rutNormalizado = rut.replace(".", "");

        for (Empleado e : empleados) {
            String rutGuardado = e.getRut().replace(".", "");

            if (rutGuardado.equalsIgnoreCase(rutNormalizado)) {
                return e;
            }
        }
        return null;
    }

    /**
     * Busca empleados cuyo nombre contenga el texto indicado, puede ser parcial o completo
     * 
     * @param nombre texto a buscar dentro del nombre
     * @return lista de empleados que coinciden con la búsqueda
     */
    public ArrayList<Empleado> buscarPorNombre(String nombre) {
        ArrayList<Empleado> resultado = new ArrayList<>();

        for (Empleado e : empleados) {
            if (e.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    /**
     * Muestra todos los empleados que se pudieron listar y cuantos son.
     */
    public void listarTodos() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados cargados en el sistema.");
            return;
        }

        System.out.println("Mostrando " + empleados.size() + " empleado(s):\n");

        for (Empleado e : empleados) {
            System.out.println(e);
            System.out.println(" \n ------------------------------ \n");
        }
    }
}