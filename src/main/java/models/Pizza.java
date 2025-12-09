package models;

public class Pizza {
    private int id;
    private String name;
    private String description;
    private double price;
    private Size size;

    public enum Size {
        SMALL(25),
        MEDIUM(30),
        LARGE(35),
        XL(40);

        private final int diameter;

        Size(int diameter) {
            this.diameter = diameter;
        }

        public int getDiameter() {
            return diameter;
        }
    }

    public Pizza() {}

    public Pizza(int id, String name, String description, double price, Size size) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.size = size;
    }

    // Геттеры и сеттеры
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return String.format("Pizza{id=%d, name='%s', price=%.2f, size=%s}",
                id, name, price, size);
    }
}