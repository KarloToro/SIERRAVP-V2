/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.killa.sierravp.service;

import com.killa.sierravp.domain.Alumno;
import jakarta.persistence.EntityManager;
import com.killa.sierravp.config.DBConfig;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class AlumnoService {

    // Constructor que inicializa la fábrica de sesiones de Hibernate
    public AlumnoService() {
    }
    
    // Método para consultar el rendimiento de un alumno por su ID
    public Alumno findByCodigo(int codigo) {
        EntityManager em = DBConfig.getEntityManager();
        
        try {
            return em.createQuery(
                "SELECT a FROM Alumno a " +
                "LEFT JOIN FETCH a.clases c " +
                "LEFT JOIN FETCH c.curso cu " +
                "LEFT JOIN FETCH cu.clases " +
                "WHERE a.codigo = :codigo", Alumno.class)
                .setParameter("codigo", codigo)
                .getSingleResult();
        } finally {
            em.close();
        }
    }

    public void create(Alumno alumno) {
        EntityManager em = DBConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(alumno);
        em.getTransaction().commit();
        em.close();
    }
    
    // Método para obtener todos los alumnos de una facultad
    public List<Alumno> allAlumnosFromFacultad(int facultadID) {
        EntityManager em = DBConfig.getEntityManager();
        try {
            TypedQuery<Alumno> query = em.createQuery(
                    "SELECT a FROM Alumno a WHERE a.facultad.id = :facultadID", Alumno.class);
            query.setParameter("facultadID", facultadID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Alumno> getAlumnosByClaseId(int codigoClase) {
        EntityManager em = DBConfig.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM Alumno a WHERE a.clases.id :codigoClase", Alumno.class)
                    .setParameter("codigoClase", codigoClase)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
/*

public List<Alumno> allAlumnosFromFacultad(int facultadID) {
        EntityManager em = DBConfig.getEntityManager();
        try {
            TypedQuery<Alumno> query = em.createQuery(
                    "SELECT a FROM Alumno a WHERE a.facultad.id = :facultadID", Alumno.class);
            query.setParameter("facultadID", facultadID);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
*/