package com.ecommerce.service;

import com.ecommerce.dto.AppDtos.*;
import com.ecommerce.model.Order;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(String userEmail, PlaceOrderRequest request);
    OrderResponse getOrderById(Long id);
    List<OrderResponse> getMyOrders(String userEmail);
    List<OrderResponse> getAllOrders();
    OrderResponse updateOrderStatus(Long id, Order.OrderStatus status);
    OrderResponse updatePaymentStatus(Long id, Order.PaymentStatus paymentStatus);
}
