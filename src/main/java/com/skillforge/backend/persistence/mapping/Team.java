package com.skillforge.backend.persistence.mapping;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Représente une équipe ou un département dans l'organisation.
 */
@Entity
@Table(name = "team", schema = "skillforge",
        uniqueConstraints = @UniqueConstraint(columnNames = "tem_name"))
public class Team implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tem_id")
    private Long id;

    @Column(name = "tem_name", nullable = false, length = 100, unique = true)
    private String name;

    @Column(name = "tem_desc")
    private String description;

    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = false)
    private Set<User> users = new HashSet<>();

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    // ======================
    // Helpers
    // ======================

    public void addUser(User user) {
        users.add(user);
        user.setTeam(this);
    }

    public void removeUser(User user) {
        users.remove(user);
        user.setTeam(null);
    }
}