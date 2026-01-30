package vn.edu.giadinh.bakery.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "role",uniqueConstraints = {@UniqueConstraint(name = "uk_role_name", columnNames = "name")})
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // name VARCHAR(50) UNIQUE NOT NULL
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    // mapped by user_role
    @ManyToMany(mappedBy = "roles")
    private Set<Users> users;

    public Long getId() {return id;}
    public String getName() {return name;}
    public Set<Users> getUsers() {return users;}

    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setUsers(Set<Users> users) {this.users = users;}
}
