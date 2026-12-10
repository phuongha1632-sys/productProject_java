package models;

import java.io.Serializable;

public abstract class Product implements IAction, Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String category;
    private double price;
    private boolean isAvailable;

    public Product() {
    }

    public Product(String id, String name, String category, double price, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.category = category;
        setPrice(price); // tránh bị lỗi khi khởi tạo trực tiếp
        this.isAvailable = isAvailable;
    }

    public String getId() {
        return id;
    }

    public void setID(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("giá không được âm" + price);
        }
        this.price = price;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Phan tram giam gia phai nam trong khoang 0..100: " + percent);
        }
        return price * (1 - percent / 100.0);
    }

    @Override
    public String displayInfo() {
        return "ID: " + id
                + ", Name: " + name
                + ", Category: " + category
                + ", Price: " + price
                + ", Available: " + isAvailable;
    }

    @Override
    public abstract double calculateTotalPrice() throws IllegalStateException;
}