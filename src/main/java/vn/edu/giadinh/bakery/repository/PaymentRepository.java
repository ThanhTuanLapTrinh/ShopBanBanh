package vn.edu.giadinh.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.giadinh.bakery.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment,Long> {}
