package com.university.service;

import com.university.dao.ChairDao;
import com.university.dao.FacultyDao;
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
class ChairServiceTest {

    @Mock
    private ChairDao chairDao;

    @Mock
    private FacultyDao facultyDao;

    @InjectMocks
    private ChairService chairService;

    private Faculty testFaculty;
    private Chair testChair;

    @BeforeEach
    void setUp() {
        testFaculty = new Faculty("ФИВТ", "ФИВТ");
        testFaculty.setId(1L);
        testChair = new Chair(testFaculty, "КПИ-01", "Кафедра программной инженерии", "КПИ");
        testChair.setId(1L);
    }

    @Test
    void testCreate() {
        when(facultyDao.findById(1L)).thenReturn(Optional.of(testFaculty));
        when(chairDao.save(any(Chair.class))).thenReturn(testChair);

        Chair result = chairService.create(1L, "КПИ-01", "Кафедра программной инженерии", "КПИ");

        assertNotNull(result);
        assertEquals("КПИ-01", result.getCode());
        verify(chairDao, times(1)).save(any(Chair.class));
    }

    @Test
    void testCreateFacultyNotFound() {
        when(facultyDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            chairService.create(99L, "Код", "Кафедра", "КК");
        });
    }

    @Test
    void testFindAll() {
        List<Chair> chairs = Arrays.asList(testChair, new Chair(testFaculty, "КИС-01", "Кафедра информационных систем", "КИС"));
        when(chairDao.findAll()).thenReturn(chairs);

        List<Chair> result = chairService.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void testFindById() {
        when(chairDao.findById(1L)).thenReturn(Optional.of(testChair));

        Optional<Chair> result = chairService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("КПИ", result.get().getShortName());
    }

    @Test
    void testUpdate() {
        when(chairDao.findById(1L)).thenReturn(Optional.of(testChair));
        when(facultyDao.findById(1L)).thenReturn(Optional.of(testFaculty));
        when(chairDao.update(any(Chair.class))).thenReturn(testChair);

        Chair result = chairService.update(1L, 1L, "Новый код", "Новое название", "НН");

        assertEquals("Новый код", result.getCode());
        verify(chairDao, times(1)).update(any(Chair.class));
    }

    @Test
    void testDelete() {
        doNothing().when(chairDao).deleteById(1L);

        chairService.delete(1L);

        verify(chairDao, times(1)).deleteById(1L);
    }
}