public class Test {
    public static void main(String[] args) {
        //============= 1.trường hợp hợp lệ (PhysicalProduct & DigitalProduct)=============//
        try {
            Product spvl = new PhysicalProduct(
                    "Sp01", "Điện thoại di động", "Đồ điện tử", "30x20x40", "black",
                    8500000.0, 300, true, 350, 200);
            System.out.println("=== Đã tạo sản phẩm vật lý hợp lệ ===");
            System.out.println(spvl.displayInfo());
            System.out.println("Giá sau giảm 15%: " + spvl.applyDiscount(15));
            System.out.println("Tổng tiền: " + spvl.calculateTotalPrice());

            Product spdt = new DigitalProduct(
                    "Dgt01", "Bài giảng Toán", "slides", 350000, true,
                    0.15, "http://ngoiTruong/toan/bai13");
            System.out.println("\n=== Đã tạo sản phẩm điện tử hợp lệ ===");
            System.out.println(spdt.displayInfo());
            System.out.println("Giá sau giảm 10%: " + spdt.applyDiscount(10));
            System.out.println("Tổng tiền: " + spdt.calculateTotalPrice());
        } catch (Exception e) {
            System.out.println("Lỗi ngoài ý muốn ở nhóm hợp lệ: " + e.getMessage());
        } finally {
            System.out.println("--- Kết thúc nhóm test hợp lệ ---");
        }

        //==============2.lỗi IllegalArgumentException (giá âm / dung lượng âm)================//
        try {
            System.out.println("\n=== Test IllegalArgumentException ===");
            Product spLoiGia = new DigitalProduct(
                    "Dgt02", "Slide lỗi giá", "slides", -10000, true,
                    12.0, "http://ngoiTruong/toan/loi");
            System.out.println(spLoiGia.displayInfo());
        } catch (IllegalArgumentException e) {
            System.out.println("Bắt được IllegalArgumentException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Bắt được Exception khác: " + e.getMessage());
        } finally {
            System.out.println("--- Kết thúc test IllegalArgumentException ---");
        }

        //==============3.lỗi IllegalStateException (hết hàng: stockQuantity = 0)=============//
        try {
            System.out.println("\n=== Test IllegalStateException ===");
            PhysicalProduct outOfStockProduct = new PhysicalProduct(
                    "P02", "Bàn phím cơ", "Gear", "36x13x4", "Trắng",
                    900000, 0, true, 0.8, 30000);
            System.out.println(outOfStockProduct.calculateTotalPrice());
        } catch (IllegalStateException e) {
            System.out.println("Bắt được IllegalStateException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Bắt được Exception khác: " + e.getMessage());
        } finally {
            System.out.println("=== Kết thúc toàn bộ chương trình Test ===");
        }
    }
}