package com.university.service;

import com.university.dao.CurriculumDao;
import com.university.entity.Curriculum;
import java.util.List;
import java.util.Optional;

public class CurriculumService {
    
    private CurriculumDao curriculumDao = new CurriculumDao();
    
    public Curriculum create(String academicYear, String speciality, String qualification, 
                             String formEducation, String nameCurriculum, Integer course) {
        Curriculum curriculum = new Curriculum(academicYear, speciality, qualification, 
                                               formEducation, nameCurriculum, course);
        return curriculumDao.save(curriculum);
    }
    
    public List<Curriculum> findAll() {
        return curriculumDao.findAll();
    }
    
    public Optional<Curriculum> findById(Long id) {
        return curriculumDao.findById(id);
    }
    
    public Curriculum update(Long id, String academicYear, String speciality, String qualification,
                             String formEducation, String nameCurriculum, Integer course) {
        Curriculum curriculum = curriculumDao.findById(id)
            .orElseThrow(() -> new RuntimeException("Учебный план не найден"));
        curriculum.setAcademicYear(academicYear);
        curriculum.setSpeciality(speciality);
        curriculum.setQualification(qualification);
        curriculum.setFormEducation(formEducation);
        curriculum.setNameCurriculum(nameCurriculum);
        curriculum.setCourse(course);
        return curriculumDao.update(curriculum);
    }
    
    public void delete(Long id) {
        curriculumDao.deleteById(id);
    }
}