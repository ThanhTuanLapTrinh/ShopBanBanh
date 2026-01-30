package vn.edu.giadinh.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.giadinh.bakery.model.Order;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
