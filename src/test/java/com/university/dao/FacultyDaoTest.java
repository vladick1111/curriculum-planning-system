package com.university.dao;

import com.university.entity.Faculty;
import com.university.util.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class FacultyDaoTest {

    private static EntityManagerFactory emf;
    private FacultyDao facultyDao;

    @BeforeAll
    static void setUpAll() {
        emf = Persistence.createEntityManagerFactory("curriculumPU");
        // Очищаем таблицу faculty перед всеми тестами
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createNativeQuery("TRUNCATE TABLE faculty RESTART IDENTITY CASCADE").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    @AfterAll
    static void tearDownAll() {
        if (emf != null) emf.close();
    }

    @BeforeEach
    void setUp() {
        facultyDao = new FacultyDao();
        // Очищаем БД перед каждым тестом
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Faculty").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    @Test
    void testSave() {
        Faculty faculty = new Faculty("Тестовый факультет", "ТФ");
        Faculty saved = facultyDao.save(faculty);

        assertNotNull(saved.getId());
        assertEquals("Тестовый факультет", saved.getFullName());
    }

    @Test
    void testFindById() {
        Faculty faculty = new Faculty("ФИВТ", "ФИВТ");
        Faculty saved = facultyDao.save(faculty);

        Optional<Faculty> found = facultyDao.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("ФИВТ", found.get().getFullName());
    }

    @Test
    void testFindAll() {
        facultyDao.save(new Faculty("ФИВТ", "ФИВТ"));
        facultyDao.save(new Faculty("ФЭУ", "ФЭУ"));

        List<Faculty> faculties = facultyDao.findAll();

        assertEquals(2, faculties.size());
    }

    @Test
    void testUpdate() {
        Faculty faculty = new Faculty("Старое название", "СН");
        Faculty saved = facultyDao.save(faculty);

        saved.setFullName("Новое название");
        Faculty updated = facultyDao.update(saved);

        assertEquals("Новое название", updated.getFullName());
    }

    @Test
    void testDeleteById() {
        Faculty faculty = new Faculty("Для удаления", "ДУ");
        Faculty saved = facultyDao.save(faculty);

        facultyDao.deleteById(saved.getId());

        Optional<Faculty> found = facultyDao.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}