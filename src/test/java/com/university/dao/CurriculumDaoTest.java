package com.university.dao;

import com.university.entity.Curriculum;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CurriculumDaoTest {

    private static EntityManagerFactory emf;
    private CurriculumDao curriculumDao;

    @BeforeAll
    static void setUpAll() {
        emf = Persistence.createEntityManagerFactory("curriculumPU");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createNativeQuery("TRUNCATE TABLE curriculum RESTART IDENTITY CASCADE").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    @AfterAll
    static void tearDownAll() {
        if (emf != null) emf.close();
    }

    @BeforeEach
    void setUp() {
        curriculumDao = new CurriculumDao();

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Curriculum").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    @Test
    void testSave() {
        Curriculum curriculum = new Curriculum("2024-2025", "09.03.01 Информатика", "Бакалавр", "Очная", "План ИВТ", 1);

        Curriculum saved = curriculumDao.save(curriculum);

        assertNotNull(saved.getId());
        assertEquals("2024-2025", saved.getAcademicYear());
    }

    @Test
    void testFindById() {
        Curriculum curriculum = new Curriculum("2024-2025", "09.03.01 Информатика", "Бакалавр", "Очная", "План ИВТ", 1);
        Curriculum saved = curriculumDao.save(curriculum);

        Optional<Curriculum> found = curriculumDao.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("План ИВТ", found.get().getNameCurriculum());
    }

    @Test
    void testFindAll() {
        curriculumDao.save(new Curriculum("2024-2025", "09.03.01 Информатика", "Бакалавр", "Очная", "План ИВТ", 1));
        curriculumDao.save(new Curriculum("2024-2025", "38.03.01 Экономика", "Бакалавр", "Очная", "План ЭК", 1));

        List<Curriculum> curricula = curriculumDao.findAll();

        assertEquals(2, curricula.size());
    }

    @Test
    void testUpdate() {
        Curriculum curriculum = new Curriculum("2024-2025", "Старое направление", "Бакалавр", "Очная", "Старый план", 1);
        Curriculum saved = curriculumDao.save(curriculum);

        saved.setSpeciality("Новое направление");
        saved.setNameCurriculum("Новый план");
        Curriculum updated = curriculumDao.update(saved);

        assertEquals("Новое направление", updated.getSpeciality());
        assertEquals("Новый план", updated.getNameCurriculum());
    }

    @Test
    void testDeleteById() {
        Curriculum curriculum = new Curriculum("2024-2025", "Для удаления", "Бакалавр", "Очная", "План", 1);
        Curriculum saved = curriculumDao.save(curriculum);

        curriculumDao.deleteById(saved.getId());

        Optional<Curriculum> found = curriculumDao.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}