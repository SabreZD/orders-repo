package za.ac.cput.ordersystem.service;

import za.ac.cput.ordersystem.domain.Order;
import za.ac.cput.ordersystem.domain.OrderRequestDTO;

import java.util.List;

public interface IOrderService {
    Order create(OrderRequestDTO order);
    Order read(String id);
    List<Order> getAll();
    Order update(Order order);
    void delete(String id);
}
