public class DigitalProduct extends Product {
    private double fileSizeMB;
    private String downloadUrl;

    public DigitalProduct() {
        super();
    }

    public DigitalProduct(String id, String name, String category, double price, boolean isAvailable,
                          double fileSizeMB, String downloadUrl) {
        super(id, name, category, price, isAvailable);
        this.fileSizeMB = fileSizeMB;
        this.downloadUrl = downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setFileSizeMB(double fileSizeMB) {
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
}