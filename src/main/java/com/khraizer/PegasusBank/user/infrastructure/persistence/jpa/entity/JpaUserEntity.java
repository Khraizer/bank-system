package com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "users")
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class JpaUserEntity {
    @Id
    @Column(name = "id", columnDefinition = "UUID")
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "first_name",nullable = false, length = 100)
    private String firstName;

    @Column(name = "last_name",nullable = false, length = 100)
    private String lastName;

    @Email(message = "The email format is invalid.")
    @Column(name = "email", nullable = false, length = 100)
    private String email;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private JpaRoleEntity role;

    @Column(name = "password", nullable = false)
    private String password;

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public UUID getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPassword() {
        return password;
    }

    public JpaRoleEntity getRole() {
        return role;
    }

    public String getUserId() {
        return userId;
    }

    public JpaUserEntity setEmail(String email) {
        this.email = email;
        return this;
    }

    public JpaUserEntity setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public JpaUserEntity setId(UUID id) {
        this.id = id;
        return this;
    }

    public JpaUserEntity setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public JpaUserEntity setPassword(String password) {
        this.password = password;
        return this;
    }

    public JpaUserEntity setRole(JpaRoleEntity role) {
        this.role = role;
        return this;
    }

    public JpaUserEntity setUserId(String userId) {
        this.userId = userId;
        return this;
    }
}
