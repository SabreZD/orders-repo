package za.ac.cput.ordersystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.ordersystem.domain.Order;

public interface OrderRepository extends JpaRepository<Order,String> {
}
