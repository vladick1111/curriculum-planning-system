package com.university.dao;

import com.university.entity.Chair;
import com.university.entity.Curriculum;
import com.university.entity.Discipline;
import com.university.entity.Faculty;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DisciplineDaoTest {

    private static EntityManagerFactory emf;
    private DisciplineDao disciplineDao;
    private CurriculumDao curriculumDao;
    private ChairDao chairDao;
    private FacultyDao facultyDao;

    @BeforeAll
    static void setUpAll() {
        emf = Persistence.createEntityManagerFactory("curriculumPU");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createNativeQuery("TRUNCATE TABLE discipline RESTART IDENTITY CASCADE").executeUpdate();
        em.createNativeQuery("TRUNCATE TABLE chair RESTART IDENTITY CASCADE").executeUpdate();
        em.createNativeQuery("TRUNCATE TABLE curriculum RESTART IDENTITY CASCADE").executeUpdate();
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
        disciplineDao = new DisciplineDao();
        curriculumDao = new CurriculumDao();
        chairDao = new ChairDao();
        facultyDao = new FacultyDao();

        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.createQuery("DELETE FROM Discipline").executeUpdate();
        em.createQuery("DELETE FROM Chair").executeUpdate();
        em.createQuery("DELETE FROM Curriculum").executeUpdate();
        em.createQuery("DELETE FROM Faculty").executeUpdate();
        em.getTransaction().commit();
        em.close();
    }

    private Curriculum createTestCurriculum() {
        Curriculum curriculum = new Curriculum("2024-2025", "09.03.01 Информатика", "Бакалавр", "Очная", "План ИВТ", 1);
        return curriculumDao.save(curriculum);
    }

    private Chair createTestChair() {
        Faculty faculty = new Faculty("Тестовый факультет", "ТФ");
        Faculty savedFaculty = facultyDao.save(faculty);
        Chair chair = new Chair(savedFaculty, "КПИ-01", "Кафедра программной инженерии", "КПИ");
        return chairDao.save(chair);
    }

    @Test
    void testSave() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        Discipline discipline = new Discipline(curriculum, chair, "Программирование на Java", 1, 1, 32, 32, 16, true, false);

        Discipline saved = disciplineDao.save(discipline);

        assertNotNull(saved.getId());
        assertEquals("Программирование на Java", saved.getNameDiscipline());
    }

    @Test
    void testFindById() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        Discipline discipline = new Discipline(curriculum, chair, "Базы данных", 1, 2, 32, 16, 16, true, false);
        Discipline saved = disciplineDao.save(discipline);

        Optional<Discipline> found = disciplineDao.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Базы данных", found.get().getNameDiscipline());
    }

    @Test
    void testFindAll() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        disciplineDao.save(new Discipline(curriculum, chair, "Дисциплина 1", 1, 1, 32, 16, 16, true, false));
        disciplineDao.save(new Discipline(curriculum, chair, "Дисциплина 2", 1, 2, 32, 16, 16, false, true));

        List<Discipline> disciplines = disciplineDao.findAll();

        assertEquals(2, disciplines.size());
    }

    @Test
    void testFindByCurriculumId() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        disciplineDao.save(new Discipline(curriculum, chair, "Дисциплина 1", 1, 1, 32, 16, 16, true, false));
        disciplineDao.save(new Discipline(curriculum, chair, "Дисциплина 2", 1, 2, 32, 16, 16, false, true));

        List<Discipline> disciplines = disciplineDao.findByCurriculumId(curriculum.getId());

        assertEquals(2, disciplines.size());
    }

    @Test
    void testUpdate() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        Discipline discipline = new Discipline(curriculum, chair, "Старое название", 1, 1, 32, 16, 16, true, false);
        Discipline saved = disciplineDao.save(discipline);

        saved.setNameDiscipline("Новое название");
        saved.setLecture(48);
        Discipline updated = disciplineDao.update(saved);

        assertEquals("Новое название", updated.getNameDiscipline());
        assertEquals(48, updated.getLecture());
    }

    @Test
    void testDeleteById() {
        Curriculum curriculum = createTestCurriculum();
        Chair chair = createTestChair();
        Discipline discipline = new Discipline(curriculum, chair, "Для удаления", 1, 1, 32, 16, 16, true, false);
        Discipline saved = disciplineDao.save(discipline);

        disciplineDao.deleteById(saved.getId());

        Optional<Discipline> found = disciplineDao.findById(saved.getId());
        assertFalse(found.isPresent());
    }
}