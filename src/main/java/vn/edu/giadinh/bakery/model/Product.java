package vn.edu.giadinh.bakery.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // name VARCHAR(255) NOT NULL
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    // FK → category(id)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // style VARCHAR(100)
    @Column(name = "style", length = 100)
    private String style;

    // price DECIMAL(12,2) NOT NULL
    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    // original_price DECIMAL(12,2)
    @Column(name = "original_price", precision = 12, scale = 2)
    private BigDecimal originalPrice;

    // quantity INT DEFAULT 0
    @Column(name = "quantity")
    private Integer quantity = 0;

    // description TEXT
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // image_url VARCHAR(255)
    @Column(name = "image_url", length = 255)
    private String imageUrl;

    // status TINYINT DEFAULT 1
    @Column(name = "status")
    private Integer status = 1;

    // created_at TIMESTAMP
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // updated_at TIMESTAMP
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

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
    public Category getCategory() {
        return category;
    }

    public String getStyle() {
        return style;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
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

    // Setter


}
