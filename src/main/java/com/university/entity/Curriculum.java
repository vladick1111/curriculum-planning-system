package com.university.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "curriculum")
public class Curriculum {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "academic_year", nullable = false)
    private String academicYear;
    
    @Column(name = "speciality", nullable = false)
    private String speciality;
    
    @Column(name = "qualification", nullable = false)
    private String qualification;
    
    @Column(name = "form_education", nullable = false)
    private String formEducation;
    
    @Column(name = "name_curriculum", nullable = false)
    private String nameCurriculum;
    
    @Column(name = "course", nullable = false)
    private Integer course;
    
    @OneToMany(mappedBy = "curriculum", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Discipline> disciplines = new ArrayList<>();
    
    public Curriculum() {}
    
    public Curriculum(String academicYear, String speciality, String qualification, 
                      String formEducation, String nameCurriculum, Integer course) {
        this.academicYear = academicYear;
        this.speciality = speciality;
        this.qualification = qualification;
        this.formEducation = formEducation;
        this.nameCurriculum = nameCurriculum;
        this.course = course;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAcademicYear() { return academicYear; }
    public void setAcademicYear(String academicYear) { this.academicYear = academicYear; }
    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getFormEducation() { return formEducation; }
    public void setFormEducation(String formEducation) { this.formEducation = formEducation; }
    public String getNameCurriculum() { return nameCurriculum; }
    public void setNameCurriculum(String nameCurriculum) { this.nameCurriculum = nameCurriculum; }
    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }
    public List<Discipline> getDisciplines() { return disciplines; }
    public void setDisciplines(List<Discipline> disciplines) { this.disciplines = disciplines; }
}