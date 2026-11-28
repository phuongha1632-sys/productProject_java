public class Product {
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
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public String getID() {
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
        this.price = price;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public double applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            return price;
        }
        return price * (1 - percent / 100.0);
    }

    public String displayInfo() {
        return "ID: " + id
                + ", Name: " + name
                + ", Category: " + category
                + ", Price: " + price
                + ", Available: " + isAvailable;
    }
}