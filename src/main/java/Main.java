import models.*;
import services.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static PizzaService pizzaService = new PizzaService();
    private static CustomerService customerService = new CustomerService();
    private static OrderService orderService = new OrderService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Система заказов пиццы ===\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    showAllPizzas();
                    break;
                case 2:
                    filterPizzasBySize();
                    break;
                case 3:
                    showAllCustomers();
                    break;
                case 4:
                    findOrdersByCustomer();
                    break;
                case 5:
                    createNewOrder();
                    break;
                case 6:
                    showAllOrders();
                    break;
                case 0:
                    running = false;
                    System.out.println("До свидания!");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Показать все пиццы");
        System.out.println("2. Фильтровать пиццы по размеру");
        System.out.println("3. Показать всех клиентов");
        System.out.println("4. Найти заказы по клиенту");
        System.out.println("5. Создать новый заказ");
        System.out.println("6. Показать все заказы");
        System.out.println("0. Выход");
    }

    private static void showAllPizzas() {
        System.out.println("\n=== Все пиццы ===");
        List<Pizza> pizzas = pizzaService.getAllPizzas();
        if (pizzas.isEmpty()) {
            System.out.println("Пиццы не найдены.");
        } else {
            for (Pizza pizza : pizzas) {
                System.out.printf("%d. %s - Цена: %.2f руб. | Размер: %s (%d см)%n",
                        pizza.getId(),
                        pizza.getName(),
                        pizza.getPrice(),
                        pizza.getSize(),
                        pizza.getSize().getDiameter());
            }
        }
    }

    private static void filterPizzasBySize() {
        System.out.println("\n=== Фильтр пицц по размеру ===");
        System.out.println("1. SMALL (25 см)");
        System.out.println("2. MEDIUM (30 см)");
        System.out.println("3. LARGE (35 см)");
        System.out.println("4. XL (40 см)");

        int choice = getIntInput("Выберите размер: ");
        Pizza.Size size = null;

        switch (choice) {
            case 1: size = Pizza.Size.SMALL; break;
            case 2: size = Pizza.Size.MEDIUM; break;
            case 3: size = Pizza.Size.LARGE; break;
            case 4: size = Pizza.Size.XL; break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }

        List<Pizza> filteredPizzas = pizzaService.filterPizzasBySize(size);
        if (filteredPizzas.isEmpty()) {
            System.out.println("Пиццы с размером " + size + " не найдены.");
        } else {
            System.out.println("\n=== Пиццы размера " + size + " ===");
            for (Pizza pizza : filteredPizzas) {
                System.out.printf("%d. %s - %.2f руб.%n",
                        pizza.getId(),
                        pizza.getName(),
                        pizza.getPrice());
            }
        }
    }

    private static void showAllCustomers() {
        System.out.println("\n=== Все клиенты ===");
        List<Customer> customers = customerService.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("Клиенты не найдены.");
        } else {
            for (Customer customer : customers) {
                System.out.printf("%d. %s - %s - %s%n",
                        customer.getId(),
                        customer.getName(),
                        customer.getEmail(),
                        customer.getPhone());
            }
        }
    }

    private static void findOrdersByCustomer() {
        System.out.println("\n=== Поиск заказов по клиенту ===");
        int customerId = getIntInput("Введите ID клиента: ");

        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Клиент не найден.");
            return;
        }

        List<Order> orders = orderService.getOrdersByCustomer(customer);
        if (orders.isEmpty()) {
            System.out.println("Заказы для клиента " + customer.getName() + " не найдены.");
        } else {
            System.out.println("\n=== Заказы клиента: " + customer.getName() + " ===");
            for (Order order : orders) {
                System.out.printf("Заказ #%d: %.2f руб., статус: %s, дата: %s%n",
                        order.getId(),
                        order.getTotalAmount(),
                        order.getStatus(),
                        order.getOrderDate());
            }
        }
    }

    private static void createNewOrder() {
        System.out.println("\n=== Создание нового заказа ===");

        // Выбор клиента
        showAllCustomers();
        int customerId = getIntInput("\nВведите ID клиента: ");
        Customer customer = customerService.getCustomerById(customerId);

        if (customer == null) {
            System.out.println("Клиент не найден.");
            return;
        }

        // Создание заказа
        Order order = orderService.createOrder(customer);
        System.out.println("Создан заказ #" + order.getId());

        // Добавление пицц в заказ
        boolean addingPizzas = true;
        while (addingPizzas) {
            showAllPizzas();
            int pizzaId = getIntInput("\nВведите ID пиццы для добавления (0 для завершения): ");

            if (pizzaId == 0) {
                addingPizzas = false;
                continue;
            }

            Pizza pizza = pizzaService.getPizzaById(pizzaId);
            if (pizza == null) {
                System.out.println("Пицца не найдена.");
                continue;
            }

            int quantity = getIntInput("Введите количество: ");
            if (quantity <= 0) {
                System.out.println("Количество должно быть положительным.");
                continue;
            }

            orderService.addPizzaToOrder(order.getId(), pizza, quantity);
            System.out.printf("Добавлено: %s x%d = %.2f руб.%n",
                    pizza.getName(), quantity, pizza.getPrice() * quantity);
        }

        System.out.printf("\nИтоговая сумма заказа: %.2f руб.%n", order.getTotalAmount());
        System.out.println("Заказ успешно создан!");
    }

    private static void showAllOrders() {
        System.out.println("\n=== Все заказы ===");
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("Заказы не найдены.");
        } else {
            double totalRevenue = orderService.calculateTotalRevenue();
            for (Order order : orders) {
                System.out.printf("Заказ #%d: Клиент: %s, Сумма: %.2f руб., Статус: %s%n",
                        order.getId(),
                        order.getCustomer().getName(),
                        order.getTotalAmount(),
                        order.getStatus());
            }
            System.out.printf("\nОбщая выручка: %.2f руб.%n", totalRevenue);
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Пожалуйста, введите число: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        return value;
    }
}