
package com.killa.sierravp.repository;

import com.killa.sierravp.domain.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import com.killa.sierravp.config.DBConfig;
import jakarta.persistence.TypedQuery;

public class UsuarioRepository {
    
    EntityManager em = DBConfig.getEntityManager();

    public UsuarioRepository() {
    }

    public Usuario findByCorreoAndContraseña(String correo, String contraseña) {
        try {
            TypedQuery<Usuario> query = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.correo = :correo AND u.contraseña = :contraseña", Usuario.class);
            query.setParameter("correo", correo);
            query.setParameter("contraseña", contraseña);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public Usuario findById(int dni) {
        return em.find(Usuario.class, dni);
    }

    public void update(Usuario usuario) {
        em.getTransaction().begin();
        em.merge(usuario);
        em.getTransaction().commit();
    }
}
