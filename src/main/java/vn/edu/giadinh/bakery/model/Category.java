package vn.edu.giadinh.bakery.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="category", uniqueConstraints = {@UniqueConstraint(name = "uk_category_name", columnNames = "name")})
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // name VARCHAR(100) NOT NULL UNIQUE
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    // description VARCHAR(255)
    @Column(name = "description", length = 255)
    private String description;

    // status TINYINT DEFAULT 1
    @Column(name = "status")
    private Integer status = 1;

    // created_at TIMESTAMP
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // updated_at TIMESTAMP
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // 1 Category - N Product
    @OneToMany(
            mappedBy = "category",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL
    )
    private List<Product> products;

    // ===============================
    // Lifecycle callback
    // ===============================
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getter

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public Integer getStatus() {
        return status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public List<Product> getProducts() {
        return products;
    }

    // Setter

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatus(Integer status) {
        this.status = status;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
