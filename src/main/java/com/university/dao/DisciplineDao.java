package com.university.dao;

import com.university.entity.Discipline;
import com.university.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class DisciplineDao {
    
    public Discipline save(Discipline discipline) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(discipline);
            em.getTransaction().commit();
            return discipline;
        } finally {
            em.close();
        }
    }
    
    public Optional<Discipline> findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Discipline discipline = em.find(Discipline.class, id);
            return Optional.ofNullable(discipline);
        } finally {
            em.close();
        }
    }
    
    public List<Discipline> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Discipline> query = em.createQuery("SELECT d FROM Discipline d", Discipline.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Discipline> findByCurriculumId(Long curriculumId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Discipline> query = em.createQuery(
                "SELECT d FROM Discipline d WHERE d.curriculum.id = :curriculumId", Discipline.class);
            query.setParameter("curriculumId", curriculumId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Discipline update(Discipline discipline) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Discipline updated = em.merge(discipline);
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
            Discipline discipline = em.find(Discipline.class, id);
            if (discipline != null) {
                em.remove(discipline);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}