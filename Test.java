import controller.Management;
import models.*;

public class Test {
    public static void main(String[] args) {
        //============= 1. truong hop hop le (PhysicalProduct & DigitalProduct) =============//
        try {
            Product spvl = new PhysicalProduct(
                    "Sp01", "Dien thoai di dong", "Do dien tu", "30x20x40", "black",
                    8500000.0, 300, true, 350, 200);
            System.out.println("=== Da tao san pham vat ly hop le ===");
            System.out.println(spvl.displayInfo());
            System.out.println("Gia sau giam 15%: " + spvl.applyDiscount(15));
            System.out.println("Tong tien: " + spvl.calculateTotalPrice());

            Product spdt = new DigitalProduct(
                    "Dgt01", "Bai giang Toan", "slides", 350000, true,
                    0.15, "http://ngoiTruong/toan/bai13");
            System.out.println("\n=== Da tao san pham dien tu hop le ===");
            System.out.println(spdt.displayInfo());
            System.out.println("Gia sau giam 10%: " + spdt.applyDiscount(10));
            System.out.println("Tong tien: " + spdt.calculateTotalPrice());
        } catch (Exception e) {
            System.out.println("Loi ngoai y muon o nhom hop le: " + e.getMessage());
        } finally {
            System.out.println("--- Ket thuc nhom test hop le ---");
        }

        //============== 2. loi IllegalArgumentException (gia am / dung luong am) ================//
        try {
            System.out.println("\n=== Test IllegalArgumentException ===");
            Product spLoiGia = new DigitalProduct(
                    "Dgt02", "Slide loi gia", "slides", -10000, true,
                    12.0, "http://ngoiTruong/toan/loi");
            System.out.println(spLoiGia.displayInfo());
        } catch (IllegalArgumentException e) {
            System.out.println("Bat duoc IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Bat duoc Exception khac: " + e.getMessage());
        } finally {
            System.out.println("--- Ket thuc test IllegalArgumentException ---");
        }

        //============== 3. loi IllegalStateException (het hang: stockQuantity = 0) =============//
        try {
            System.out.println("\n=== Test IllegalStateException ===");
            PhysicalProduct outOfStockProduct = new PhysicalProduct(
                    "P02", "Ban phim co", "Gear", "36x13x4", "Trang",
                    900000, 0, true, 0.8, 30000);
            System.out.println(outOfStockProduct.calculateTotalPrice());
        } catch (IllegalStateException e) {
            System.out.println("Bat duoc IllegalStateException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Bat duoc Exception khac: " + e.getMessage());
        } finally {
            System.out.println("=== Ket thuc toan bo chuong trinh Test ===");
        }
        //============== 4. Test Management: them, xoa, ghi/doc file =============//
        try {
            Management mg = new Management();
            Product sp1 = new PhysicalProduct(
                    "Sp01", "Dien thoai di dong", "Do dien tu", "30x20x40", "black",
                    8500000.0, 300, true, 350, 200);
            Product sp2 = new DigitalProduct(
                    "Dgt01", "Bai giang Toan", "slides", 350000, true,
                    0.15, "http://ngoiTruong/toan/bai13");

            mg.addItem(sp1);
            mg.addItem(sp2);
            mg.printAll();

            mg.saveToTextFile("test_products.txt");
            mg.saveToBinaryFile("test_products.dat");
        } catch (Exception e) {
            System.out.println("Loi test Management: " + e.getMessage());
        }
    }
}