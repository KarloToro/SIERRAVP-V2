package com.killa.sierravp.client;

import com.killa.sierravp.config.DBConfig;
import java.util.Scanner;

public class SIERRAVP_transaccional {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==========================================================================");
        System.out.println("Bienvenido a la Demo de SIERRAVP - Módulo de Interfaz Distribuida");
        System.out.println("==========================================================================");

        boolean conectado = DBConfig.inicializarConexion();
        boolean salir = false;

        while (!salir) {

            System.out.println("\n==========================================================================");
            System.out.println("SIERRAVP - Sistema de Información Académica Distribuido");
            System.out.println("==========================================================================");

            if (conectado) {
                System.out.println("Estado BD: CONECTADO");
            } else {
                System.out.println("Estado BD: DESCONECTADO");
            }

            // Si no existe configuración o no se puede conectar
            if (!conectado) {

                System.out.println("⚠️ BASE DE DATOS NO CONFIGURADA O INACCESIBLE");
                System.out.println("1. [⚙️] Preparar Entorno (Configurar Base de Datos)");
                System.out.println("2. Salir");
                System.out.print("Opción: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {

                    case 1:
                        prepararEntorno(scanner);

                        // Reintentar conexión
                        conectado = DBConfig.inicializarConexion();

                        if (conectado) {
                            System.out.println("✅ Entorno configurado correctamente.");
                        } else {
                            System.out.println("❌ No fue posible establecer conexión.");
                        }
                        break;

                    case 2:
                        salir = true;
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                }

                continue;
            }

            // Menú principal normal
            System.out.println("\nSeleccione su Rol para interactuar con el sistema distribuido:");
            System.out.println("1. [PROFESOR] - Ingresar Notas e Información Académica");
            System.out.println("2. [ALUMNO]   - Consultar Rendimiento y Estadísticas");
            System.out.println("3. [SISTEMA]  - Ejecutar Procesos Batch (CRA y Rankings)");
            System.out.println("4. [⚙️] Configurar / Cambiar Base de Datos");
            System.out.println("5. Salir de la Aplicación");
            System.out.print("Opción: ");

            int rol = scanner.nextInt();
            scanner.nextLine();

            switch (rol) {

                case 1:
                    menuProfesor();
                    break;

                case 2:
                    menuAlumno();
                    break;

                case 3:
                    menuSistema();
                    break;

                case 4:
                    prepararEntorno(scanner);

                    conectado = DBConfig.inicializarConexion();

                    if (conectado) {
                        System.out.println("✅ Configuración actualizada correctamente.");
                    } else {
                        System.out.println("❌ No se pudo conectar usando la nueva configuración.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema de demostración...");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }

        scanner.close();
    }

    private static void prepararEntorno(Scanner scanner) {

        System.out.println("\n--- CONFIGURACIÓN DEL ENTORNO DE BASE DE DATOS ---");

        System.out.print("Ingrese la IP de MySQL (ej. localhost): ");
        String ip = scanner.nextLine();

        System.out.print("Ingrese el Puerto de MySQL (ej. 3306): ");
        String puerto = scanner.nextLine();

        System.out.print("Ingrese el Usuario de MySQL: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese la Contraseña de MySQL: ");
        String password = scanner.nextLine();

        String dbName = "sierravp_transaccional";

        try {

            DBConfig.guardarConfiguracion(
                    ip,
                    puerto,
                    dbName,
                    usuario,
                    password
            );

            System.out.println("\n✅ Archivo database.properties generado correctamente.");

        } catch (Exception e) {

            System.out.println("\n❌ Error al guardar la configuración.");
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------------------
    // MENÚ PROFESOR
    // ---------------------------------------------------------------------
    private static void menuProfesor() {

        System.out.println("\n--- MÓDULO DE INTERFAZ: PROFESOR ---");
        System.out.println("1. Registrar Evaluaciones (Parcial, Final, Continua) [UC-02]");
        System.out.println("2. Volver al menú principal");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        if (opcion == 1) {
            ProfesorClient.ingresarNotas();
        }
    }

    // ---------------------------------------------------------------------
    // MENÚ ALUMNO
    // ---------------------------------------------------------------------
    private static void menuAlumno() {

        System.out.println("\n--- MÓDULO DE INTERFAZ: ALUMNO ---");
        System.out.println("1. Consultar Información de Rendimiento Histórico [UC-03]");
        System.out.println("2. Ver Estadísticas Consolidadas de la Clase [UC-04]");
        System.out.println("3. Volver al menú principal");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {

            case 1:
                AlumnoClient.consultarRendimiento();
                break;

            case 2:
                AlumnoClient.verEstadisticasClase();
                break;

            default:
                break;
        }
    }

    // ---------------------------------------------------------------------
    // MENÚ SISTEMA
    // ---------------------------------------------------------------------
    private static void menuSistema() {

        System.out.println("\n--- MÓDULO DE SERVICIOS CENTRALES: SISTEMA ---");
        System.out.println("1. Forzar ejecución del Cálculo de CRA por clase [UC-05]");
        System.out.println("2. Generar Ranking General por Facultad y Escuela [UC-06]");
        System.out.println("3. Volver al menú principal");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();

        switch (opcion) {

            case 1:
                System.out.println("Ejecutando algoritmo de cálculo de CRA ponderado por sección...");
                System.out.println("[OK] CRA calculado exitosamente en el Servidor de Datos.");
                break;

            case 2:
                System.out.println("Procesando ordenamiento de alumnos y asignación de puestos...");
                System.out.println("[OK] Rankings actualizados en la Base de Datos Analítica.");
                break;

            default:
                break;
        }
    }
}