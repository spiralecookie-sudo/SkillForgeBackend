package com.skillforge.backend.persistence.mapping;

import com.skillforge.backend.persistence.AssessmentLevel;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Représente une évaluation de compétence (auto-évaluation ou manager).
 */
@Entity
@Table(name = "assessment", schema = "skillforge")
public class Assessment extends BaseTimestampEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asm_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cpt_id", nullable = false)
    private Competency competency;

    @Column(name = "asm_date", nullable = false)
    private LocalDate assessmentDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "asm_level", length = 20)
    private AssessmentLevel level;

    // ======================
    // Getters / Setters
    // ======================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Competency getCompetency() {
        return competency;
    }

    public void setCompetency(Competency competency) {
        this.competency = competency;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }

    public AssessmentLevel getLevel() {
        return level;
    }

    public void setLevel(AssessmentLevel level) {
        this.level = level;
    }
}