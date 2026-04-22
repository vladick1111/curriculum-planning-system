package com.university.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "chair")
public class Chair {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = false)
    private Faculty faculty;
    
    @Column(name = "code", nullable = false)
    private String code;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column(name = "short_name", nullable = false)
    private String shortName;
    
    public Chair() {}
    
    public Chair(Faculty faculty, String code, String fullName, String shortName) {
        this.faculty = faculty;
        this.code = code;
        this.fullName = fullName;
        this.shortName = shortName;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Faculty getFaculty() { return faculty; }
    public void setFaculty(Faculty faculty) { this.faculty = faculty; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }
}