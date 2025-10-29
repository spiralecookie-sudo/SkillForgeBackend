package com.skillforge.backend.persistence.mapping;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

/**
 * Classe de base pour les entités avec champs de création et de mise à jour.
 * <p>
 * Cette classe est pensée pour éviter la duplication des colonnes :
 * cre_date et upd_date dans les tables JPA.
 */
@MappedSuperclass
public abstract class BaseTimestampEntity {

    @Column(name = "cre_date", nullable = false, updatable = false)
    private LocalDateTime creDate;

    @Column(name = "upd_date", nullable = false)
    private LocalDateTime updDate;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.creDate = now;
        this.updDate = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updDate = LocalDateTime.now();
    }

    public LocalDateTime getCreDate() {
        return creDate;
    }

    public void setCreDate(LocalDateTime creDate) {
        this.creDate = creDate;
    }

    public LocalDateTime getUpdDate() {
        return updDate;
    }

    public void setUpdDate(LocalDateTime updDate) {
        this.updDate = updDate;
    }
}
