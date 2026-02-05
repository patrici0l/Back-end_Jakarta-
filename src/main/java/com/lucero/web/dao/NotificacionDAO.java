package com.lucero.web.dao;

import com.lucero.web.model.Notificacion;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class NotificacionDAO {
    
    @PersistenceContext(unitName = "primary")
    private EntityManager em;

    public void insertar(Notificacion n) {
        em.persist(n);
    }
}