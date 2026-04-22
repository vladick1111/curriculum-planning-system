package com.university.dao;

import com.university.entity.Chair;
import com.university.entity.Faculty;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ChairDaoTest {

    private static EntityManagerFactory emf;
    private ChairDao chairDao;
    private FacultyDao facultyDao;

    @BeforeAll
    static void setUpAll() {
        emf = Persistence.createEntityManagerFactory("curriculumPU");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createNativeQuery("TRUNCATE TABLE chair RESTART IDENTITY CASCADE").executeUpdate();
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
        chairDao = new ChairDao();
        facultyDao = new FacultyDao();

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Chair").executeUpdate();
        em.createQuery("DELETE FROM Faculty").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    private Faculty createTestFaculty() {
        Faculty faculty = new Faculty("Тестовый факультет", "ТФ");
        return facultyDao.save(faculty);
    }

    @Test
    void testSave() {
        Faculty faculty = createTestFaculty();
        Chair chair = new Chair(faculty, "КПИ-01", "Кафедра программной инженерии", "КПИ");

        Chair saved = chairDao.save(chair);

        assertNotNull(saved.getId());
        assertEquals("КПИ-01", saved.getCode());
    }

    @Test
    void testFindById() {
        Faculty faculty = createTestFaculty();
        Chair chair = new Chair(faculty, "КПИ-01", "Кафедра программной инженерии", "КПИ");
        Chair saved = chairDao.save(chair);

        Optional<Chair> found = chairDao.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("КПИ", found.get().getShortName());
    }

    @Test
    void testFindAll() {
        Faculty faculty = createTestFaculty();
        chairDao.save(new Chair(faculty, "КПИ-01", "Кафедра программной инженерии", "КПИ"));
        chairDao.save(new Chair(faculty, "КИС-01", "Кафедра информационных систем", "КИС"));

        List<Chair> chairs = chairDao.findAll();

        assertEquals(2, chairs.size());
    }

    @Test
    void testFindByFacultyId() {
        Faculty faculty = createTestFaculty();
        chairDao.save(new Chair(faculty, "КПИ-01", "Кафедра программной инженерии", "КПИ"));
        chairDao.save(new Chair(faculty, "КИС-01", "Кафедра информационных систем", "КИС"));

        List<Chair> chairs = chairDao.findByFacultyId(faculty.getId());

        assertEquals(2, chairs.size());
    }

    @Test
    void testUpdate() {
        Faculty faculty = createTestFaculty();
        Chair chair = new Chair(faculty, "СТАРЫЙ", "Старое название", "СН");
        Chair saved = chairDao.save(chair);

        saved.setCode("НОВЫЙ");
        saved.setFullName("Новое название");
        Chair updated = chairDao.update(saved);

        assertEquals("НОВЫЙ", updated.getCode());
        assertEquals("Новое название", updated.getFullName());
    }

    @Test
    void testDeleteById() {
        Faculty faculty = createTestFaculty();
        Chair chair = new Chair(faculty, "ДЛЯ_УДАЛЕНИЯ", "Для удаления", "ДУ");
        Chair saved = chairDao.save(chair);

        chairDao.deleteById(saved.getId());

        Optional<Chair> found = chairDao.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}