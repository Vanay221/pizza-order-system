package services;

import models.Pizza;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PizzaService {
    private List<Pizza> pizzas;

    public PizzaService() {
        this.pizzas = new ArrayList<>();
        initializeSamplePizzas();
    }

    private void initializeSamplePizzas() {
        pizzas.add(new Pizza(1, "Margherita",
                "Classic tomato and mozzarella", 12.99, Pizza.Size.MEDIUM));
        pizzas.add(new Pizza(2, "Pepperoni",
                "Tomato sauce, mozzarella, pepperoni", 14.99, Pizza.Size.MEDIUM));
        pizzas.add(new Pizza(3, "Hawaiian",
                "Tomato sauce, mozzarella, ham, pineapple", 13.99, Pizza.Size.MEDIUM));
        pizzas.add(new Pizza(4, "Vegetarian",
                "Tomato sauce, mozzarella, mushrooms, peppers, onions", 13.49, Pizza.Size.MEDIUM));
        pizzas.add(new Pizza(5, "Meat Lovers",
                "Tomato sauce, mozzarella, pepperoni, sausage, bacon", 16.99, Pizza.Size.LARGE));
    }

    public List<Pizza> getAllPizzas() {
        return new ArrayList<>(pizzas);
    }

    public Pizza getPizzaById(int id) {
        return pizzas.stream()
                .filter(pizza -> pizza.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Pizza> filterPizzasBySize(Pizza.Size size) {
        return pizzas.stream()
                .filter(pizza -> pizza.getSize() == size)
                .collect(Collectors.toList());
    }

    public List<Pizza> filterPizzasByPrice(double maxPrice) {
        return pizzas.stream()
                .filter(pizza -> pizza.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public void addPizza(Pizza pizza) {
        // Генерируем новый ID
        int newId = pizzas.stream()
                .mapToInt(Pizza::getId)
                .max()
                .orElse(0) + 1;
        pizza.setId(newId);
        pizzas.add(pizza);
    }
}