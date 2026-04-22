package com.university.dao;

import com.university.entity.Faculty;
import com.university.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class FacultyDao {
    
    public Faculty save(Faculty faculty) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(faculty);
            em.getTransaction().commit();
            return faculty;
        } finally {
            em.close();
        }
    }
    
    public Optional<Faculty> findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Faculty faculty = em.find(Faculty.class, id);
            return Optional.ofNullable(faculty);
        } finally {
            em.close();
        }
    }
    
    public List<Faculty> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Faculty> query = em.createQuery("SELECT f FROM Faculty f", Faculty.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Faculty update(Faculty faculty) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Faculty updated = em.merge(faculty);
            em.getTransaction().commit();
            return updated;
        } finally {
            em.close();
        }
    }
    
    public void deleteById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Faculty faculty = em.find(Faculty.class, id);
            if (faculty != null) {
                em.remove(faculty);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}