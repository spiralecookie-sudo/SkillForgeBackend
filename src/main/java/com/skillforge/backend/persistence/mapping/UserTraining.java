package com.skillforge.backend.persistence.mapping;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Table d'association enrichie entre User et Training.
 */
@Entity
@Table(name = "user_training", schema = "skillforge",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usr_id", "trn_id"}))
public class UserTraining extends BaseTimestampEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "utr_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trn_id", nullable = false)
    private Training training;

    @Column(name = "trn_enroll_date", nullable = false)
    private LocalDate enrollDate = LocalDate.now();

    @Column(name = "trn_complete_date")
    private LocalDate completeDate;

    @Column(name = "status", length = 20)
    private String status;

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

    public Training getTraining() {
        return training;
    }

    public void setTraining(Training training) {
        this.training = training;
    }

    public LocalDate getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(LocalDate enrollDate) {
        this.enrollDate = enrollDate;
    }

    public LocalDate getCompleteDate() {
        return completeDate;
    }

    public void setCompleteDate(LocalDate completeDate) {
        this.completeDate = completeDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}