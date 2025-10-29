package com.skillforge.backend.persistence.mapping;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Représente une compétence (ex : Java, Leadership, Communication...).
 */
@Entity
@Table(name = "competency", schema = "skillforge",
        uniqueConstraints = @UniqueConstraint(columnNames = "cpt_name"))
public class Competency extends BaseTimestampEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cpt_id")
    private Long id;

    @Column(name = "cpt_name", nullable = false, length = 100)
    private String name;

    @OneToMany(mappedBy = "competency", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Assessment> assessments = new HashSet<>();

    // ======================
    // Getters / Setters
    // ======================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Assessment> getAssessments() {
        return assessments;
    }

    public void setAssessments(Set<Assessment> assessments) {
        this.assessments = assessments;
    }

    // ======================
    // Helpers
    // ======================

    public void addAssessment(Assessment assessment) {
        assessments.add(assessment);
        assessment.setCompetency(this);
    }

    public void removeAssessment(Assessment assessment) {
        assessments.remove(assessment);
        assessment.setCompetency(null);
    }
}