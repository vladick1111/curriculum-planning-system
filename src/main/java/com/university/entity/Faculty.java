package com.university.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "faculty")
public class Faculty {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column(name = "short_name", nullable = false)
    private String shortName;
    
    @OneToMany(mappedBy = "faculty", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Chair> chairs = new ArrayList<>();
    
    public Faculty() {}
    
    public Faculty(String fullName, String shortName) {
        this.fullName = fullName;
        this.shortName = shortName;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }
    public List<Chair> getChairs() { return chairs; }
    public void setChairs(List<Chair> chairs) { this.chairs = chairs; }
}