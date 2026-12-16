package org.workshop_booking.app_user;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "app_user")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    @Email
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false)
    private Role role;

    public AppUser() {
    }

    public AppUser(String fullName, String email, String passwordHash, Role role) {
	this.fullName = fullName;
	this.email = email;
	this.passwordHash = passwordHash;
	this.role = role;
    }

    public Long getId() {
	return id;
    }

    public String getFullName() {
	return fullName;
    }

    public String getEmail() {
	return email;
    }

    public String getPasswordHash() {
	return passwordHash;
    }

    public Role getRole() {
	return role;
    }
}
