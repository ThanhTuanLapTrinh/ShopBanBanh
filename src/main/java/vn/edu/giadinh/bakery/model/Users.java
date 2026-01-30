package vn.edu.giadinh.bakery.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "users", uniqueConstraints = {@UniqueConstraint(name = "uk_users_username", columnNames = "username")})
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // username VARCHAR(100) UNIQUE NOT NULL
    @Column(name = "username", nullable = false, length = 100)
    private String username;

    // password VARCHAR(255) NOT NULL
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    // status TINYINT DEFAULT 1
    @Column(name = "status")
    private Integer status = 1;

    // created_at TIMESTAMP
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // user_role
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;

    // lifecycle
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {return id;}
    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public Integer getStatus() {return status;}
    public LocalDateTime getCreatedAt() {return createdAt;}
    public Set<Role> getRoles() {return roles;}

    public void setId(Long id) {this.id = id;}
    public void setUsername(String username) {this.username = username;}
    public void setPassword(String password) {this.password = password;}
    public void setStatus(Integer status) {this.status = status;}
    public void setCreatedAt(LocalDateTime createdAt) {this.createdAt = createdAt;}
    public void setRoles(Set<Role> roles) {this.roles = roles;}
}
