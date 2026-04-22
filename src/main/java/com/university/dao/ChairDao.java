package com.university.dao;

import com.university.entity.Chair;
import com.university.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

public class ChairDao {
    
    public Chair save(Chair chair) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(chair);
            em.getTransaction().commit();
            return chair;
        } finally {
            em.close();
        }
    }
    
    public Optional<Chair> findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            Chair chair = em.find(Chair.class, id);
            return Optional.ofNullable(chair);
        } finally {
            em.close();
        }
    }
    
    public List<Chair> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Chair> query = em.createQuery("SELECT c FROM Chair c", Chair.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Chair> findByFacultyId(Long facultyId) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            TypedQuery<Chair> query = em.createQuery(
                "SELECT c FROM Chair c WHERE c.faculty.id = :facultyId", Chair.class);
            query.setParameter("facultyId", facultyId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Chair update(Chair chair) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Chair updated = em.merge(chair);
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
            Chair chair = em.find(Chair.class, id);
            if (chair != null) {
                em.remove(chair);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}