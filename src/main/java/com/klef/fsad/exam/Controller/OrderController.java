package com.klef.fsad.exam.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.Service.OrderService;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    // Add Order (POST)
    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    // Get all Orders (GET)
    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return service.getAllOrders(); // ✅ use instance
    }

    // Get Order by ID (GET)
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable int id) {
        return service.getOrderById(id); // ✅ use instance
    }
}