package vn.edu.giadinh.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.giadinh.bakery.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
