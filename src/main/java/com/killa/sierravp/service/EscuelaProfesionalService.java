/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.killa.sierravp.service;

import com.killa.sierravp.domain.EscuelaProfesional;
import jakarta.persistence.EntityManager;
import com.killa.sierravp.config.DBConfig;
/**
 *
 * @author karlo
 */
public class EscuelaProfesionalService {
    EntityManager em = DBConfig.getEntityManager();

    // Constructor que inicializa la fábrica de sesiones de Hibernate
    public EscuelaProfesionalService() {
    }
    
    public void create(EscuelaProfesional escuelaProfesional) {
        EntityManager em = DBConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(escuelaProfesional);
        em.getTransaction().commit();
        em.close();
    }
}
