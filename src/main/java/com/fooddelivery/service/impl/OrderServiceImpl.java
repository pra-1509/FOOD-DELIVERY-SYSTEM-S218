package com.fooddelivery.service.impl;

import com.fooddelivery.dto.CartItemDto;
import com.fooddelivery.dto.OrderRequest;
import com.fooddelivery.model.FoodItem;
import com.fooddelivery.model.Order;
import com.fooddelivery.model.OrderItem;
import com.fooddelivery.repository.OrderRepository;
import com.fooddelivery.service.FoodItemService;
import com.fooddelivery.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private FoodItemService foodItemService;

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public List<Order> getOrdersByEmail(String email) {
        return orderRepository.findByEmail(email);
    }

    @Override
    @Transactional
    public Order placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setFirstName(orderRequest.getFirstName());
        order.setLastName(orderRequest.getLastName());
        order.setEmail(orderRequest.getEmail());
        order.setStreet(orderRequest.getStreet());
        order.setCity(orderRequest.getCity());
        order.setState(orderRequest.getState());
        order.setZipcode(orderRequest.getZipcode());
        order.setCountry(orderRequest.getCountry());
        order.setPhone(orderRequest.getPhone());
        order.setSubtotal(orderRequest.getSubtotal());
        order.setDeliveryFee(orderRequest.getDeliveryFee());
        order.setTotal(orderRequest.getTotal());

        List<OrderItem> orderItems = new ArrayList<>();
        
        for (CartItemDto cartItem : orderRequest.getCartItems()) {
            FoodItem foodItem = foodItemService.getFoodItemById(cartItem.getFoodId());
            if (foodItem != null) {
                OrderItem orderItem = new OrderItem();
                orderItem.setFoodId(foodItem.getFoodId());
                orderItem.setFoodName(foodItem.getFoodName());
                orderItem.setFoodPrice(foodItem.getFoodPrice());
                orderItem.setQuantity(cartItem.getQuantity());
                orderItem.setTotal(foodItem.getFoodPrice() * cartItem.getQuantity());
                orderItem.setOrder(order);
                orderItems.add(orderItem);
            }
        }
        
        order.setOrderItems(orderItems);
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order != null) {
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }
}