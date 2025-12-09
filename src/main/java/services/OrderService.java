package services;

import models.Customer;
import models.Order;
import models.Pizza;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OrderService {
    private List<Order> orders;
    private int nextOrderId;

    public OrderService() {
        this.orders = new ArrayList<>();
        this.nextOrderId = 1;
    }

    public Order createOrder(Customer customer) {
        Order order = new Order(nextOrderId++, customer);
        orders.add(order);
        return order;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        return orders.stream()
                .filter(order -> order.getCustomer().getId() == customer.getId())
                .collect(Collectors.toList());
    }

    public List<Order> getOrdersByCustomerId(int customerId) {
        return orders.stream()
                .filter(order -> order.getCustomer().getId() == customerId)
                .collect(Collectors.toList());
    }

    public Order getOrderById(int orderId) {
        return orders.stream()
                .filter(order -> order.getId() == orderId)
                .findFirst()
                .orElse(null);
    }

    public boolean addPizzaToOrder(int orderId, Pizza pizza, int quantity) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.addItem(pizza, quantity);
            return true;
        }
        return false;
    }

    public boolean updateOrderStatus(int orderId, Order.OrderStatus status) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(status);
            return true;
        }
        return false;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public double calculateTotalRevenue() {
        return orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }
}