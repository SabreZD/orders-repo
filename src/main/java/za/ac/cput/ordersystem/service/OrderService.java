package za.ac.cput.ordersystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.ordersystem.domain.Customer;
import za.ac.cput.ordersystem.domain.Order;
import za.ac.cput.ordersystem.domain.OrderRequestDTO;
import za.ac.cput.ordersystem.factory.OrderFactory;
import za.ac.cput.ordersystem.repository.OrderRepository;

import java.util.List;

@Service
public class OrderService implements IOrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository){
        this.repository = repository;
    }


    @Override
    public Order create(OrderRequestDTO request) {
        Order order;
        switch (request.type.toLowerCase()) {

            case "instore":
                order = OrderFactory.createInStoreOrder(
                        request.immediatePayment,
                        request.cashierName
                );
                break;

            case "online":
                order = OrderFactory.createOnlineOrder(
                        request.deliveryAddress,
                        request.shippingCode
                );
                break;

            default:
                throw new IllegalArgumentException("Invalid order type");
        }

        if (request.customerId != null) {
            Customer customer = new Customer.Builder()
                    .id(request.customerId)
                    .build();

            order.setCustomer(customer);
        }

        return repository.save(order);
    }

    @Override
    public Order read(String id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Order> getAll() {
        return repository.findAll();
    }

    @Override
    public Order update(Order order) {
        if (order == null) return null;
        return repository.save(order);
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }
}
