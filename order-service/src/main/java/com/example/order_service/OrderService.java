package com.example.order_service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();

    // Create Order
    public Order createOrder(Order order) {

        order.setId((long) (orders.size() + 1));

        orders.add(order);

        return order;
    }

    // Get Order by ID
    public Order getOrderById(Long id) {

        for (Order order : orders) {

            if (order.getId().equals(id)) {
                return order;
            }
        }

        return null;
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orders;
    }

    // Update Order
    public Order updateOrder(Long id, Order updatedOrder) {

        for (Order order : orders) {

            if (order.getId().equals(id)) {

                order.setCustomerName(updatedOrder.getCustomerName());
                order.setProductName(updatedOrder.getProductName());
                order.setQuantity(updatedOrder.getQuantity());
                order.setPrice(updatedOrder.getPrice());

                return order;
            }
        }

        return null;
    }
}
