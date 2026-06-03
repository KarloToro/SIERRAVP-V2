package com.killa.sierravp.client;

import com.killa.sierravp.config.DBConfig;
import java.util.Scanner;

public class SIERRAVP {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. Intentar conectar automáticamente al iniciar
        boolean conectado = DBConfig.inicializarConexion();
        
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL SIERRAVP ===");
            if (!conectado) {
                System.out.println("⚠️ BASE DE DATOS NO CONFIGURADA O INACCESIBLE");
            }
            System.out.println("1. Entrar al Sistema (Profesores / Alumnos)");
            System.out.println("2. [⚙️] Preparar Entorno (Configurar Base de Datos)");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            if (opcion == 1) {
                if (!conectado) {
                    System.out.println("❌ No puede entrar al sistema sin configurar el entorno primero.");
                } else {
                    // Aquí derivas a tus otros clientes (AlumnoClient, ProfesorClient, etc.)
                    System.out.println("Ingresando al sistema...");
                }
            } 
            else if (opcion == 2) {
                prepararEntorno(scanner);
                // Reintentar conexión tras guardar los datos
                conectado = DBConfig.inicializarConexion(); 
            } 
            else if (opcion == 3) {
                System.out.println("Saliendo...");
                break;
            }
        }
    }

    private static void prepararEntorno(Scanner scanner) {
        System.out.println("\n--- CONFIGURACIÓN DEL ENTORNO DE BASE DE DATOS ---");
        
        System.out.print("Ingrese la IP de MySQL (ej. localhost o IP de Windows): ");
        String ip = scanner.nextLine();
        
        System.out.print("Ingrese el Puerto de MySQL (por defecto 3306): ");
        String port = scanner.nextLine();
        
        System.out.print("Ingrese el Usuario de MySQL (ej. root o usuario especial): ");
        String user = scanner.nextLine();
        
        System.out.print("Ingrese la Contraseña de MySQL: ");
        String pass = scanner.nextLine();
        
        String dbName = "sierravp_transaccional"; // Nombre estándar del proyecto

        try {
            DBConfig.guardarConfiguracion(ip, port, dbName, user, pass);
            System.out.println("✅ Archivo 'database.properties' generado con éxito.");
        } catch (Exception e) {
            System.out.println("❌ Error al guardar el archivo de configuración.");
            e.printStackTrace();
        }
    }
}