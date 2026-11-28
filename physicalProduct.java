public class PhysicalProduct extends Product {
    private String dimensions;
    private String color;
    private double weightKg;
    private int stockQuantity;
    private double shippingFee;

    public PhysicalProduct() {
        super();
    }

    public PhysicalProduct(String id, String name, String category, double price,
                           boolean isAvailable, String dimensions, String color,
                           double weightKg, int stockQuantity, double shippingFee) {
        super(id, name, category, price, isAvailable);
        this.dimensions = dimensions;
        this.color = color;
        this.weightKg = weightKg;
        this.stockQuantity = stockQuantity;
        this.shippingFee = shippingFee;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public double getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(double shippingFee) {
        this.shippingFee = shippingFee;
    }
}