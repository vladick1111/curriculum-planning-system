package com.university.service;

import com.university.dao.DisciplineDao;
import com.university.dao.CurriculumDao;
import com.university.dao.ChairDao;
import com.university.entity.Discipline;
import com.university.entity.Curriculum;
import com.university.entity.Chair;
import java.util.List;
import java.util.Optional;

public class DisciplineService {
    
    private DisciplineDao disciplineDao = new DisciplineDao();
    private CurriculumDao curriculumDao = new CurriculumDao();
    private ChairDao chairDao = new ChairDao();
    
    public Discipline create(Long curriculumId, Long chairId, String nameDiscipline,
                             Integer course, Integer semester, Integer lecture,
                             Integer laboratory, Integer practical, Boolean examen, Boolean setOff) {
        Curriculum curriculum = curriculumDao.findById(curriculumId)
            .orElseThrow(() -> new RuntimeException("Учебный план не найден"));
        Chair chair = chairDao.findById(chairId)
            .orElseThrow(() -> new RuntimeException("Кафедра не найдена"));
        Discipline discipline = new Discipline(curriculum, chair, nameDiscipline, course, semester,
                                               lecture, laboratory, practical, examen, setOff);
        return disciplineDao.save(discipline);
    }
    
    public List<Discipline> findAll() {
        return disciplineDao.findAll();
    }
    
    public Optional<Discipline> findById(Long id) {
        return disciplineDao.findById(id);
    }
    
    public List<Discipline> findByCurriculumId(Long curriculumId) {
        return disciplineDao.findByCurriculumId(curriculumId);
    }
    
    public Discipline update(Long id, Long curriculumId, Long chairId, String nameDiscipline,
                             Integer course, Integer semester, Integer lecture,
                             Integer laboratory, Integer practical, Boolean examen, Boolean setOff) {
        Discipline discipline = disciplineDao.findById(id)
            .orElseThrow(() -> new RuntimeException("Дисциплина не найдена"));
        Curriculum curriculum = curriculumDao.findById(curriculumId)
            .orElseThrow(() -> new RuntimeException("Учебный план не найден"));
        Chair chair = chairDao.findById(chairId)
            .orElseThrow(() -> new RuntimeException("Кафедра не найдена"));
        discipline.setCurriculum(curriculum);
        discipline.setChair(chair);
        discipline.setNameDiscipline(nameDiscipline);
        discipline.setCourse(course);
        discipline.setSemester(semester);
        discipline.setLecture(lecture);
        discipline.setLaboratory(laboratory);
        discipline.setPractical(practical);
        discipline.setExamen(examen);
        discipline.setSetOff(setOff);
        return disciplineDao.update(discipline);
    }
    
    public void delete(Long id) {
        disciplineDao.deleteById(id);
    }
}