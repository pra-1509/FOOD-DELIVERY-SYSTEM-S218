package com.fooddelivery.service;

import com.fooddelivery.model.Order;
import com.fooddelivery.dto.OrderRequest;
import java.util.List;

public interface OrderService {
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    List<Order> getOrdersByEmail(String email);
    Order placeOrder(OrderRequest orderRequest);
    Order updateOrderStatus(Long id, String status);
}