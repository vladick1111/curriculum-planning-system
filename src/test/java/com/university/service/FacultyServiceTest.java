package com.university.service;

import com.university.dao.FacultyDao;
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
class FacultyServiceTest {

    @Mock
    private FacultyDao facultyDao;

    @InjectMocks
    private FacultyService facultyService;

    private Faculty testFaculty;

    @BeforeEach
    void setUp() {
        testFaculty = new Faculty("Факультет информатики", "ФИ");
        testFaculty.setId(1L);
    }

    @Test
    void testCreate() {
        when(facultyDao.save(any(Faculty.class))).thenReturn(testFaculty);

        Faculty result = facultyService.create("Факультет информатики", "ФИ");

        assertNotNull(result);
        assertEquals("Факультет информатики", result.getFullName());
        assertEquals("ФИ", result.getShortName());
        verify(facultyDao, times(1)).save(any(Faculty.class));
    }

    @Test
    void testFindAll() {
        List<Faculty> faculties = Arrays.asList(
                new Faculty("ФИВТ", "ФИВТ"),
                new Faculty("ФЭУ", "ФЭУ")
        );
        when(facultyDao.findAll()).thenReturn(faculties);

        List<Faculty> result = facultyService.findAll();

        assertEquals(2, result.size());
        verify(facultyDao, times(1)).findAll();
    }

    @Test
    void testFindById() {
        when(facultyDao.findById(1L)).thenReturn(Optional.of(testFaculty));

        Optional<Faculty> result = facultyService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Факультет информатики", result.get().getFullName());
        verify(facultyDao, times(1)).findById(1L);
    }

    @Test
    void testFindByIdNotFound() {
        when(facultyDao.findById(99L)).thenReturn(Optional.empty());

        Optional<Faculty> result = facultyService.findById(99L);

        assertFalse(result.isPresent());
    }

    @Test
    void testUpdate() {
        when(facultyDao.findById(1L)).thenReturn(Optional.of(testFaculty));
        when(facultyDao.update(any(Faculty.class))).thenReturn(testFaculty);

        Faculty result = facultyService.update(1L, "Новое название", "НН");

        assertEquals("Новое название", result.getFullName());
        assertEquals("НН", result.getShortName());
        verify(facultyDao, times(1)).update(any(Faculty.class));
    }

    @Test
    void testUpdateNotFound() {
        when(facultyDao.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            facultyService.update(99L, "Название", "НН");
        });
    }

    @Test
    void testDelete() {
        doNothing().when(facultyDao).deleteById(1L);

        facultyService.delete(1L);

        verify(facultyDao, times(1)).deleteById(1L);
    }
}