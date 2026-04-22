package com.university.service;

import com.university.dao.DisciplineDao;
import com.university.dao.CurriculumDao;
import com.university.dao.ChairDao;
import com.university.entity.Discipline;
import com.university.entity.Curriculum;
import com.university.entity.Chair;
import com.university.entity.Faculty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DisciplineServiceTest {

    @Mock
    private DisciplineDao disciplineDao;

    @Mock
    private CurriculumDao curriculumDao;

    @Mock
    private ChairDao chairDao;

    @InjectMocks
    private DisciplineService disciplineService;

    private Curriculum testCurriculum;
    private Chair testChair;
    private Discipline testDiscipline;

    @BeforeEach
    void setUp() {
        Faculty faculty = new Faculty("ФИВТ", "ФИВТ");
        faculty.setId(1L);
        testCurriculum = new Curriculum("2024-2025", "09.03.01", "Бакалавр", "Очная", "План ИВТ", 1);
        testCurriculum.setId(1L);
        testChair = new Chair(faculty, "КПИ-01", "Кафедра программной инженерии", "КПИ");
        testChair.setId(1L);
        testDiscipline = new Discipline(testCurriculum, testChair, "Программирование", 1, 1, 32, 16, 16, true, false);
        testDiscipline.setId(1L);
    }

    @Test
    void testCreate() {
        when(curriculumDao.findById(1L)).thenReturn(Optional.of(testCurriculum));
        when(chairDao.findById(1L)).thenReturn(Optional.of(testChair));
        when(disciplineDao.save(any(Discipline.class))).thenReturn(testDiscipline);

        Discipline result = disciplineService.create(1L, 1L, "Программирование", 1, 1, 32, 16, 16, true, false);

        assertNotNull(result);
        assertEquals("Программирование", result.getNameDiscipline());
        verify(disciplineDao, times(1)).save(any(Discipline.class));
    }

    @Test
    void testCreateCurriculumNotFound() {
        when(curriculumDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            disciplineService.create(99L, 1L, "Дисциплина", 1, 1, 32, 16, 16, true, false);
        });
    }

    @Test
    void testCreateChairNotFound() {
        when(curriculumDao.findById(1L)).thenReturn(Optional.of(testCurriculum));
        when(chairDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            disciplineService.create(1L, 99L, "Дисциплина", 1, 1, 32, 16, 16, true, false);
        });
    }

    @Test
    void testFindAll() {
        List<Discipline> disciplines = Arrays.asList(testDiscipline);
        when(disciplineDao.findAll()).thenReturn(disciplines);

        List<Discipline> result = disciplineService.findAll();

        assertEquals(1, result.size());
    }

    @Test
    void testFindById() {
        when(disciplineDao.findById(1L)).thenReturn(Optional.of(testDiscipline));

        Optional<Discipline> result = disciplineService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Программирование", result.get().getNameDiscipline());
    }

    @Test
    void testUpdate() {
        when(disciplineDao.findById(1L)).thenReturn(Optional.of(testDiscipline));
        when(curriculumDao.findById(1L)).thenReturn(Optional.of(testCurriculum));
        when(chairDao.findById(1L)).thenReturn(Optional.of(testChair));
        when(disciplineDao.update(any(Discipline.class))).thenReturn(testDiscipline);

        Discipline result = disciplineService.update(1L, 1L, 1L, "Обновленная дисциплина", 2, 2, 48, 24, 24, false, true);

        assertEquals("Обновленная дисциплина", result.getNameDiscipline());
        assertEquals(2, result.getCourse());
        verify(disciplineDao, times(1)).update(any(Discipline.class));
    }

    @Test
    void testDelete() {
        doNothing().when(disciplineDao).deleteById(1L);

        disciplineService.delete(1L);

        verify(disciplineDao, times(1)).deleteById(1L);
    }
}