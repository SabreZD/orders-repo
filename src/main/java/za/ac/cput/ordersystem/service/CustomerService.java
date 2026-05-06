package za.ac.cput.ordersystem.service;

import org.springframework.stereotype.Service;
import za.ac.cput.ordersystem.domain.Customer;
import za.ac.cput.ordersystem.factory.CustomerFactory;
import za.ac.cput.ordersystem.repository.CustomerRepository;

import java.util.List;

@Service
public class CustomerService implements ICustomerService{
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer create(Customer request) {
      Customer customer = CustomerFactory.createCustomer(request.getName().getFirstName(),
        request.getName().getLastName(), request.getEmail(), request.getMobileNumber());
        return repository.save(customer);
    }

    @Override
    public Customer read(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @Override
    public Customer update(Customer customer) {
        if (customer == null) return null;
        return repository.save(customer);
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }
}
