package com.university.service;

import com.university.dao.ChairDao;
import com.university.dao.FacultyDao;
import com.university.entity.Chair;
import com.university.entity.Faculty;
import java.util.List;
import java.util.Optional;

public class ChairService {
    
    private ChairDao chairDao = new ChairDao();
    private FacultyDao facultyDao = new FacultyDao();
    
    public Chair create(Long facultyId, String code, String fullName, String shortName) {
        Faculty faculty = facultyDao.findById(facultyId)
            .orElseThrow(() -> new RuntimeException("Факультет не найден"));
        Chair chair = new Chair(faculty, code, fullName, shortName);
        return chairDao.save(chair);
    }
    
    public List<Chair> findAll() {
        return chairDao.findAll();
    }
    
    public Optional<Chair> findById(Long id) {
        return chairDao.findById(id);
    }
    
    public List<Chair> findByFacultyId(Long facultyId) {
        return chairDao.findByFacultyId(facultyId);
    }
    
    public Chair update(Long id, Long facultyId, String code, String fullName, String shortName) {
        Chair chair = chairDao.findById(id)
            .orElseThrow(() -> new RuntimeException("Кафедра не найдена"));
        Faculty faculty = facultyDao.findById(facultyId)
            .orElseThrow(() -> new RuntimeException("Факультет не найден"));
        chair.setFaculty(faculty);
        chair.setCode(code);
        chair.setFullName(fullName);
        chair.setShortName(shortName);
        return chairDao.update(chair);
    }
    
    public void delete(Long id) {
        chairDao.deleteById(id);
    }
}