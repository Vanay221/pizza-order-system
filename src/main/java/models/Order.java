package models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private int id;
    private Customer customer;
    private Date orderDate;
    private OrderStatus status;
    private List<OrderItem> items;

    public enum OrderStatus {
        NEW,
        PROCESSING,
        DELIVERING,
        COMPLETED,
        CANCELLED
    }

    public static class OrderItem {
        private Pizza pizza;
        private int quantity;

        public OrderItem(Pizza pizza, int quantity) {
            this.pizza = pizza;
            this.quantity = quantity;
        }

        public Pizza getPizza() {
            return pizza;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getTotalPrice() {
            return pizza.getPrice() * quantity;
        }
    }

    public Order() {
        this.items = new ArrayList<>();
        this.orderDate = new Date();
        this.status = OrderStatus.NEW;
    }

    public Order(int id, Customer customer) {
        this();
        this.id = id;
        this.customer = customer;
    }

    // Геттеры и сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void addItem(Pizza pizza, int quantity) {
        items.add(new OrderItem(pizza, quantity));
    }

    public double getTotalAmount() {
        return items.stream()
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();
    }

    @Override
    public String toString() {
        return String.format("Order{id=%d, customer=%s, total=%.2f, status=%s}",
                id, customer.getName(), getTotalAmount(), status);
    }
}