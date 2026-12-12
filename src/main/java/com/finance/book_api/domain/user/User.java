package com.finance.book_api.domain.user;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;

@Entity
@Table (name="users")
public class User {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String email;

    @Column(length = 255, nullable = false)
    private String password;
    
    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 255, nullable = false)
    private String company_name;

    @Column()
    private Boolean email_verified;

    @CreationTimestamp 
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(length = 50, nullable = false)
    private String role;

    protected User() {}

    public User(Long id, String email, String password, String name, String company_name,Boolean email_verifield, LocalDateTime createdAt, String role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
        this.company_name = company_name;
        this.email_verified = email_verifield;
        this.createdAt = createdAt;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public Boolean getEmail_verifield() {
        return email_verified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getRole() {
        return role;
    }

    public String getCompany_name() {
        return company_name;
    }    
}