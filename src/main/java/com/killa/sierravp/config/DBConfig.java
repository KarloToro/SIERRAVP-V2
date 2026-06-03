package com.killa.sierravp.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class DBConfig {

    private static final String CONFIG_FILE = "database.properties";
    private static EntityManagerFactory emf;

    // Métodos para verificar el estado del entorno
    public static boolean existeConfiguracion() {
        return new File(CONFIG_FILE).exists();
    }

    /**
     * Este método será llamado por tu submenú "Preparar Entorno"
     * Guarda un archivo .properties (el equivalente al .env de Python)
     */
    public static void guardarConfiguracion(String ip, String port, String dbName, String user, String pass) throws IOException {
        Properties props = new Properties();
        props.setProperty("db.ip", ip);
        props.setProperty("db.port", port);
        props.setProperty("db.name", dbName);
        props.setProperty("db.user", user);
        props.setProperty("db.pass", pass);

        try (FileOutputStream out = new FileOutputStream(CONFIG_FILE)) {
            props.store(out, "Configuración de Base de Datos - SIERRAVP");
        }
    }

    /**
     * Inicializa el EntityManagerFactory leyendo el archivo externo
     */
    public static boolean inicializarConexion() {
        if (!existeConfiguracion()) {
            System.out.println("[DBConfig] No se encontró el archivo " + CONFIG_FILE + ". Requiere inicialización.");
            return false;
        }

        try {
            Properties props = new Properties();
            try (FileInputStream in = new FileInputStream(CONFIG_FILE)) {
                props.load(in);
            }

            String url = "jdbc:mysql://" + props.getProperty("db.ip") + ":" 
            + props.getProperty("db.port") + "/" 
            + props.getProperty("db.name") + "?useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true&allowPublicKeyRetrieval=true";

            Map<String, String> properties = new HashMap<>();
            properties.put("jakarta.persistence.jdbc.driver", "com.mysql.cj.jdbc.Driver");
            properties.put("jakarta.persistence.jdbc.url", url);
            properties.put("jakarta.persistence.jdbc.user", props.getProperty("db.user"));
            properties.put("jakarta.persistence.jdbc.password", props.getProperty("db.pass"));
            properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
            
            // HBM2DDL automático: Si la BD o tablas no existen, Hibernate las creará por ti
            properties.put("hibernate.hbm2ddl.auto", "update"); 

            emf = Persistence.createEntityManagerFactory("UnidadPersistencia", properties);
            System.out.println("[DBConfig] Conexión establecida con éxito desde archivo de configuración.");
            return true;
        } catch (Exception e) {
            System.err.println("[DBConfig ERROR] Error al leer configuración o conectar a MySQL.");
            e.printStackTrace();
            return false;
        }
    }

    public static EntityManager getEntityManager() {
        if (emf == null) {
            // Intenta inicializar si no se había hecho antes
            if (!inicializarConexion()) {
                throw new IllegalStateException("La base de datos no ha sido configurada. Ejecute 'Preparar Entorno'.");
            }
        }
        return emf.createEntityManager();
    }
}