package com.LlanquihueTourM.app;

import com.LlanquihueTourM.model.Empleado;
import com.LlanquihueTourM.service.PersonaService;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal del sistema Llanquihue Tour.
 *
 * Carga los empleados (guías, operadores, proveedores) desde un archivo
 * .csv hacia una colección dinámica (ArrayList) y presenta un menú por
 * consola que permite listar todos los registros y realizar búsquedas
 * simples por rut o por nombre.
 */
public class Main {

    /**
     * Método principal. Carga los datos desde el archivo .csv y muestra
     * un menú interactivo con las operaciones disponibles sobre la
     * colección de empleados.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PersonaService service = new PersonaService();

        System.out.println("===== SISTEMA LLANQUIHUE TOUR =====");
        System.out.println("Cargando empleados desde archivo .csv...\n");
        service.cargarDesdeCSV("empleados.csv");

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Listar todos los empleados");
            System.out.println("2. Buscar empleado por RUT");
            System.out.println("3. Buscar empleado por nombre");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opción: ");

            String entrada = sc.nextLine();

            try {
                opcion = Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida, debe ingresar un número.");
                continue;
            }

            switch (opcion) {

                case 1:
                    System.out.println("\n=== LISTADO DE EMPLEADOS ===");
                    service.listarTodos();
                    break;

                case 2:
                    System.out.print("Ingrese el rut a buscar (ej: 22.222.222-2): ");
                    String rutBuscado = sc.nextLine().trim();
                    Empleado encontrado = service.buscarPorRut(rutBuscado);

                    if (encontrado != null) {
                        System.out.println("\nEmpleado encontrado:");
                        System.out.println(encontrado);
                    } else {
                        System.out.println("No se encontró un empleado con rut " + rutBuscado);
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String nombreBuscado = sc.nextLine().trim();
                    ArrayList<Empleado> coincidencias = service.buscarPorNombre(nombreBuscado);

                    if (coincidencias.isEmpty()) {
                        System.out.println("No se encontraron empleados con el nombre '" + nombreBuscado + "'");
                    } else {
                        System.out.println("\nCoincidencias para '" + nombreBuscado + "':");
                        for (Empleado e : coincidencias) {
                            System.out.println(e);
                            System.out.println("------------------------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida, intente nuevamente.");
            }
        }

        sc.close();
    }
}