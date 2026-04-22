package com.university.service;

import com.university.dao.CurriculumDao;
import com.university.entity.Curriculum;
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
class CurriculumServiceTest {

    @Mock
    private CurriculumDao curriculumDao;

    @InjectMocks
    private CurriculumService curriculumService;

    private Curriculum testCurriculum;

    @BeforeEach
    void setUp() {
        testCurriculum = new Curriculum("2024-2025", "09.03.01", "Бакалавр", "Очная", "План ИВТ", 1);
        testCurriculum.setId(1L);
    }

    @Test
    void testCreate() {
        when(curriculumDao.save(any(Curriculum.class))).thenReturn(testCurriculum);

        Curriculum result = curriculumService.create("2024-2025", "09.03.01", "Бакалавр", "Очная", "План ИВТ", 1);

        assertNotNull(result);
        assertEquals("2024-2025", result.getAcademicYear());
        verify(curriculumDao, times(1)).save(any(Curriculum.class));
    }

    @Test
    void testFindAll() {
        List<Curriculum> curricula = Arrays.asList(testCurriculum, new Curriculum("2025-2026", "38.03.01", "Бакалавр", "Очная", "План ЭК", 1));
        when(curriculumDao.findAll()).thenReturn(curricula);

        List<Curriculum> result = curriculumService.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void testFindById() {
        when(curriculumDao.findById(1L)).thenReturn(Optional.of(testCurriculum));

        Optional<Curriculum> result = curriculumService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("План ИВТ", result.get().getNameCurriculum());
    }

    @Test
    void testUpdate() {
        when(curriculumDao.findById(1L)).thenReturn(Optional.of(testCurriculum));
        when(curriculumDao.update(any(Curriculum.class))).thenReturn(testCurriculum);

        Curriculum result = curriculumService.update(1L, "2025-2026", "Обновленное направление", "Магистр", "Заочная", "Новый план", 2);

        assertEquals("Обновленное направление", result.getSpeciality());
        assertEquals(2, result.getCourse());
        verify(curriculumDao, times(1)).update(any(Curriculum.class));
    }

    @Test
    void testDelete() {
        doNothing().when(curriculumDao).deleteById(1L);

        curriculumService.delete(1L);

        verify(curriculumDao, times(1)).deleteById(1L);
    }
}