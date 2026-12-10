package models;
public class DigitalProduct extends Product {
    private double fileSizeMB;
    private String downloadUrl;

    public DigitalProduct() {
        super();
    }

    public DigitalProduct(String id, String name, String category, double price, boolean isAvailable,
                          double fileSizeMB, String downloadUrl) {
        super(id, name, category, price, isAvailable);
        setFileSizeMB(fileSizeMB);
        this.downloadUrl = downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(double fileSizeMB) {
        if(fileSizeMB <0){
            throw new IllegalArgumentException("Dung lượng không được âm" + fileSizeMB);
        }
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo()
                + ", FileSizeMB: " + fileSizeMB
                + ", DownloadUrl: " + downloadUrl;
    }

    @Override 
    public double calculateTotalPrice(){
    if(!getIsAvailable())
            throw new IllegalStateException("Sản phẩm không khả dụng");        
    if(fileSizeMB <0)
        throw new IllegalStateException("Dung lượng sản phẩm không hợp lệ" + fileSizeMB);
        return getPrice();
    }
}