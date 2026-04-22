package com.university.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "discipline")
public class Discipline {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "curriculum_id", nullable = false)
    private Curriculum curriculum;
    
    @ManyToOne
    @JoinColumn(name = "chair_id", nullable = false)
    private Chair chair;
    
    @Column(name = "name_discipline", nullable = false)
    private String nameDiscipline;
    
    @Column(name = "course", nullable = false)
    private Integer course;
    
    @Column(name = "semester", nullable = false)
    private Integer semester;
    
    @Column(name = "lecture")
    private Integer lecture;
    
    @Column(name = "laboratory")
    private Integer laboratory;
    
    @Column(name = "practical")
    private Integer practical;
    
    @Column(name = "examen")
    private Boolean examen;
    
    @Column(name = "set_off")
    private Boolean setOff;
    
    public Discipline() {}
    
    public Discipline(Curriculum curriculum, Chair chair, String nameDiscipline, 
                      Integer course, Integer semester, Integer lecture, 
                      Integer laboratory, Integer practical, Boolean examen, Boolean setOff) {
        this.curriculum = curriculum;
        this.chair = chair;
        this.nameDiscipline = nameDiscipline;
        this.course = course;
        this.semester = semester;
        this.lecture = lecture;
        this.laboratory = laboratory;
        this.practical = practical;
        this.examen = examen;
        this.setOff = setOff;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Curriculum getCurriculum() { return curriculum; }
    public void setCurriculum(Curriculum curriculum) { this.curriculum = curriculum; }
    public Chair getChair() { return chair; }
    public void setChair(Chair chair) { this.chair = chair; }
    public String getNameDiscipline() { return nameDiscipline; }
    public void setNameDiscipline(String nameDiscipline) { this.nameDiscipline = nameDiscipline; }
    public Integer getCourse() { return course; }
    public void setCourse(Integer course) { this.course = course; }
    public Integer getSemester() { return semester; }
    public void setSemester(Integer semester) { this.semester = semester; }
    public Integer getLecture() { return lecture; }
    public void setLecture(Integer lecture) { this.lecture = lecture; }
    public Integer getLaboratory() { return laboratory; }
    public void setLaboratory(Integer laboratory) { this.laboratory = laboratory; }
    public Integer getPractical() { return practical; }
    public void setPractical(Integer practical) { this.practical = practical; }
    public Boolean getExamen() { return examen; }
    public void setExamen(Boolean examen) { this.examen = examen; }
    public Boolean getSetOff() { return setOff; }
    public void setSetOff(Boolean setOff) { this.setOff = setOff; }
}