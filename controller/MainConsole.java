package controller;

import models.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainConsole {
    private Management manager = new Management();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new MainConsole().run();
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Chon chuc nang: ");
            switch (choice) {
                case 1:
                    createNewListFromConsole();
                    break;
                case 2:
                    try {
                       manager.addItem(inputOneProduct());
                    } catch (IllegalArgumentException e) {
                    System.out.println("Loi: " + e.getMessage());
                   }
                 break;
                case 3:
                    manager.printAll();
                    break;
                case 4: {
                    String id = readString("Nhap ID can tim: ");
                    Product p = manager.findById(id);
                    System.out.println(p != null ? p.displayInfo() : "Khong tim thay.");
                    break;
                }
                case 5: {
                    System.out.println("Nhap thong tin moi (ID phai trung voi san pham can sua):");
                    System.out.println(manager.updateItem(inputOneProduct()) ? "Da cap nhat." : "Khong tim thay ID.");
                    break;
                }
                case 6: {
                    String id = readString("Nhap ID can xoa: ");
                    System.out.println(manager.removeById(id) ? "Da xoa." : "Khong tim thay ID.");
                    break;
                }
                case 7:
                    manager.saveToBinaryFile(readString("Duong dan file nhi phan: "));
                    break;
                case 8:
                    manager.createNewList(manager.loadFromBinaryFile(readString("Duong dan file nhi phan: ")));
                    break;
                case 9:
                    manager.saveToTextFile(readString("Duong dan file van ban: "));
                    break;
                case 10:
                    manager.createNewList(manager.loadFromTextFile(readString("Duong dan file van ban: ")));
                    break;
                case 0:
                    running = false;
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== QUAN LY SAN PHAM =====");
        System.out.println("1. Tao danh sach moi");
        System.out.println("2. Them san pham");
        System.out.println("3. In danh sach");
        System.out.println("4. Tim theo ID");
        System.out.println("5. Cap nhat san pham");
        System.out.println("6. Xoa theo ID");
        System.out.println("7. Luu file nhi phan");
        System.out.println("8. Doc file nhi phan");
        System.out.println("9. Luu file van ban");
        System.out.println("10. Doc file van ban");
        System.out.println("0. Thoat");
    }

    private void createNewListFromConsole() {
        int n = readInt("So luong san pham: ");
        List<Product> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("--- San pham " + i + " ---");
            Product p = inputOneProduct();
            boolean duplicated = false;
            for (Product existing : list) {
                if (existing.getId().equals(p.getId())) {
                    duplicated = true;
                    break;
                }
            }
            if (duplicated) {
                System.out.println("ID trung, bo qua san pham nay.");
                i--;
            } else {
                list.add(p);
            }
        }
        manager.createNewList(list);
    }

    private Product inputOneProduct() {
        while (true) {
            System.out.println("1. San pham so (Digital)");
            System.out.println("2. San pham vat ly (Physical)");
            int type = readInt("Chon loai: ");
            if (type == 1) return inputDigitalProduct();
            if (type == 2) return inputPhysicalProduct();
            System.out.println("Lua chon khong hop le.");
        }
    }

    private DigitalProduct inputDigitalProduct() {
        String id = readString("ID: ");
        String name = readString("Ten: ");
        String category = readString("Loai: ");
        double price = readDouble("Gia: ");
        boolean available = readBoolean("Con hang? (y/n): ");
        double size = readDouble("Dung luong (MB): ");
        String url = readString("Link tai: ");
        return new DigitalProduct(id, name, category, price, available, size, url);
    }

    private PhysicalProduct inputPhysicalProduct() {
        String id = readString("ID: ");
        String name = readString("Ten: ");
        String category = readString("Loai: ");
        double price = readDouble("Gia: ");
        boolean isAvailable = readBoolean("Con hang? (y/n): ");
        String dimensions = readString("Kich thuoc: ");
        String color = readString("Mau sac: ");
        double weight = readDouble("Can nang (kg): ");
        int stockQuantity = readInt("So luong ton kho: ");
        double shippingFee = readDouble("Phi van chuyen: ");
        PhysicalProduct p = new PhysicalProduct(id, name, category, dimensions, color, price, stockQuantity, isAvailable,
                weight, shippingFee);
        p.setStockQuantity(stockQuantity);
        return p;
    }

    // ----- Ham ho tro nhap lieu -----
    private String readString(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {
            return "";
        }
        return sc.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so.");
            }
        }
    }

    private boolean readBoolean(String prompt) {
        String s = readString(prompt).toLowerCase();
        return s.equals("y") || s.equals("yes") || s.equals("true");
    }
}