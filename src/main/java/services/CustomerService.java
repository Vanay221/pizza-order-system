package services;

import models.Customer;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private List<Customer> customers;
    private int nextCustomerId;

    public CustomerService() {
        this.customers = new ArrayList<>();
        this.nextCustomerId = 1;
        initializeSampleCustomers();
    }

    private void initializeSampleCustomers() {
        customers.add(new Customer(1, "Иван Иванов", "ivan@example.com", "+79161234567", "ул. Ленина, 10"));
        customers.add(new Customer(2, "Мария Петрова", "maria@example.com", "+79169876543", "ул. Пушкина, 5"));
        customers.add(new Customer(3, "Алексей Сидоров", "alex@example.com", "+79165554433", "пр. Мира, 15"));
    }

    public Customer registerCustomer(String name, String email, String phone, String address) {
        Customer customer = new Customer(nextCustomerId++, name, email, phone, address);
        customers.add(customer);
        return customer;
    }

    public Customer getCustomerById(int id) {
        return customers.stream()
                .filter(customer -> customer.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Customer getCustomerByEmail(String email) {
        return customers.stream()
                .filter(customer -> customer.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    public boolean updateCustomer(Customer updatedCustomer) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == updatedCustomer.getId()) {
                customers.set(i, updatedCustomer);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCustomer(int id) {
        return customers.removeIf(customer -> customer.getId() == id);
    }
}