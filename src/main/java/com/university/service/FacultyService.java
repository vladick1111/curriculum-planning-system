package com.university.service;

import com.university.dao.FacultyDao;
import com.university.entity.Faculty;
import java.util.List;
import java.util.Optional;

public class FacultyService {
    
    private FacultyDao facultyDao = new FacultyDao();
    
    public Faculty create(String fullName, String shortName) {
        Faculty faculty = new Faculty(fullName, shortName);
        return facultyDao.save(faculty);
    }
    
    public List<Faculty> findAll() {
        return facultyDao.findAll();
    }
    
    public Optional<Faculty> findById(Long id) {
        return facultyDao.findById(id);
    }
    
    public Faculty update(Long id, String fullName, String shortName) {
        Faculty faculty = facultyDao.findById(id)
            .orElseThrow(() -> new RuntimeException("Факультет не найден"));
        faculty.setFullName(fullName);
        faculty.setShortName(shortName);
        return facultyDao.update(faculty);
    }
    
    public void delete(Long id) {
        facultyDao.deleteById(id);
    }
}