package com.skillforge.backend.persistence.mapping;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "\"user\"", schema = "skillforge",
        uniqueConstraints = @UniqueConstraint(columnNames = "usr_email"))
public class User extends BaseTimestampEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usr_id")
    private Long id;

    @Column(name = "usr_name", nullable = false, length = 100)
    private String name;

    @Column(name = "usr_email", nullable = false, length = 150, unique = true)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tem_id")
    private Team team;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserTraining> userTrainings = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_role",
            schema = "skillforge",
            joinColumns = @JoinColumn(name = "usr_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Set<Role> roles = new HashSet<>();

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Set<UserTraining> getUserTrainings() {
        return userTrainings;
    }

    public void setUserTrainings(Set<UserTraining> userTrainings) {
        this.userTrainings = userTrainings;
    }

    // ======================
    // Helpers
    // ======================

    public void addRole(Role role) {
        roles.add(role);
        role.getUsers().add(this);
    }

    public void removeRole(Role role) {
        roles.remove(role);
        role.getUsers().remove(this);
    }

    public void addUserTraining(UserTraining userTraining) {
        userTrainings.add(userTraining);
        userTraining.setUser(this);
    }

    public void removeUserTraining(UserTraining userTraining) {
        userTrainings.remove(userTraining);
        userTraining.setUser(null);
    }
}