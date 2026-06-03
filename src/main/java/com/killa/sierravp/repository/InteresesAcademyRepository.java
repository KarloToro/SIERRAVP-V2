/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.killa.sierravp.repository;

import com.killa.sierravp.domain.InteresesAcademicos;
import jakarta.persistence.EntityManager;
import com.killa.sierravp.config.DBConfig;
import jakarta.persistence.TypedQuery;

/**
 *
 * @author karlo
 */
public class InteresesAcademyRepository {
    EntityManager em = DBConfig.getEntityManager();
    public InteresesAcademyRepository() {
    }
    
    public InteresesAcademicos obtenerIntAcdAlumno(int codigo){
        try {
            TypedQuery<InteresesAcademicos> query = em.createQuery(
                "SELECT i FROM InteresesAcademicos i WHERE i.alumno.codigo = :codigo_alumno", InteresesAcademicos.class);
            query.setParameter("codigo_alumno", codigo);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
