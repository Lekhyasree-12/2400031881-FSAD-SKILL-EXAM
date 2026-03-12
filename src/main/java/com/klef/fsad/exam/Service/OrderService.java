package com.klef.fsad.exam.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.Repository.OrderRepo;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepo repository;

    // Add Order (POST)
    public Order addOrder(Order order) {
        return repository.save(order);
    }

    // Get all Orders
    public List<Order> getAllOrders() {
        return repository.findAll(); // ✅ use instance
    }

    // Get Order by ID
    public Order getOrderById(int id) {
        return repository.findById(id).orElse(null); // ✅ use instance
    }
}