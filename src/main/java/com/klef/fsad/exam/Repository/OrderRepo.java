package com.klef.fsad.exam.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.Order;

public interface OrderRepo extends JpaRepository<Order, Integer> {

}