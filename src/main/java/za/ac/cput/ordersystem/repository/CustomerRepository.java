package za.ac.cput.ordersystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.ordersystem.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {

}
