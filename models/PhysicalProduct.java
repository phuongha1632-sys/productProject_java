package models;
public class PhysicalProduct extends Product {
    private String dimensions;
    private String size;
    private String color;
    private double weightKg;
    private int stockQuantity;
    private double shippingFee;

    public PhysicalProduct() {
        super();
    }

    public PhysicalProduct(String id, String name, String category, String dimensions, String color,
                           double price, int stockQuantity, boolean isAvailable,
                           double weightKg, double shippingFee) 
    {
        super(id, name, category, price, isAvailable);
        this.dimensions = dimensions;
        this.color = color; 
        setStockQuantity(stockQuantity);
        this.weightKg = weightKg;
        setShippingFee(shippingFee);    
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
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
        if(stockQuantity <0){
            throw new IllegalArgumentException("số lượng tồn kho không được âm" + stockQuantity);
        }
        this.stockQuantity = stockQuantity;
    }

    public double getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(double shippingFee) {
         if(shippingFee <0){
            throw new IllegalArgumentException("phí giao hàng không được âm" + shippingFee);
        }
        this.shippingFee = shippingFee;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo()
                + ", Dimensions: " + dimensions
                + ", Size: " + size
                + ", Color: " + color
                + ", WeightKg: " + weightKg
                + ", StockQuantity: " + stockQuantity
                + ", ShippingFee: " + shippingFee;
    }
    @Override 
    public double calculateTotalPrice(){
        if(!getIsAvailable())
            throw new IllegalStateException("Sản phẩm không khả dụng");        
        if(stockQuantity <=0)
            throw new IllegalStateException("Đã hết hàng trong kho");        
        return getPrice() + getShippingFee();
    }
}