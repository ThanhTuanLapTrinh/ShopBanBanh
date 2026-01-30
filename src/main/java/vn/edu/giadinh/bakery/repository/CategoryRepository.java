package vn.edu.giadinh.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.giadinh.bakery.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
