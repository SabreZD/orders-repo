package za.ac.cput.ordersystem.controller;

import org.springframework.web.bind.annotation.*;
import za.ac.cput.ordersystem.domain.Order;
import za.ac.cput.ordersystem.domain.OrderRequestDTO;
import za.ac.cput.ordersystem.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@CrossOrigin(origins = "http://localhost:5174")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service){
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody OrderRequestDTO order){
      return service.create(order);
    }

    @GetMapping("/{id}")
    public Order read(@PathVariable String id){
        return service.read(id);
    }

    @GetMapping
    public List<Order> getAll(){
       return service.getAll();
    }

    @PutMapping
    public Order update(@RequestBody Order order){
        return service.update(order);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id){
        service.delete(id);
    }

}
