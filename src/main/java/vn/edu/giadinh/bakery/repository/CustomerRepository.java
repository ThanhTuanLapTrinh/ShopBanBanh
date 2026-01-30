package vn.edu.giadinh.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.giadinh.bakery.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
