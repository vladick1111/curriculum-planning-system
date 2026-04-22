package com.university.dao;

import com.university.entity.Curriculum;
import com.university.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class CurriculumDao {
    
    public Curriculum save(Curriculum curriculum) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(curriculum);
            em.getTransaction().commit();
            return curriculum;
        } finally {
            em.close();
        }
    }
    
    public Optional<Curriculum> findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Curriculum curriculum = em.find(Curriculum.class, id);
            return Optional.ofNullable(curriculum);
        } finally {
            em.close();
        }
    }
    
    public List<Curriculum> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Curriculum> query = em.createQuery("SELECT c FROM Curriculum c", Curriculum.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Curriculum update(Curriculum curriculum) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Curriculum updated = em.merge(curriculum);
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
            Curriculum curriculum = em.find(Curriculum.class, id);
            if (curriculum != null) {
                em.remove(curriculum);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}