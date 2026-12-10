package controller;

import models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Management implements IManagement<Product> {
    private List<Product> products;

    public Management() {
        this.products = new ArrayList<>();
    }

    public Management(List<Product> products) {
        this.products = (products != null) ? new ArrayList<>(products) : new ArrayList<>();
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public void createNewList(List<Product> newItems) {
        this.products = (newItems != null) ? new ArrayList<>(newItems) : new ArrayList<>();
    }

    @Override
    public void addItem(Product item) {
        if (item == null) return;
        if (findById(item.getId()) != null) {
            System.out.println("ID da ton tai: " + item.getId());
            return;
        }
        products.add(item);
    }

    @Override
    public boolean updateItem(Product item) {
        if (item == null) return false;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(item.getId())) {
                products.set(i, item);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removeById(String id) {
        return products.removeIf(p -> p.getId().equals(id));
    }

    @Override
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void printAll() {
        if (products.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Product p : products) {
            System.out.println(p.displayInfo());
        }
    }

    @Override
    public void saveToBinaryFile(String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(new ArrayList<>(products));
            System.out.println("Da luu file nhi phan: " + filePath);
        } catch (IOException e) {
            System.out.println("Loi ghi file nhi phan: " + e.getMessage());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Product> loadFromBinaryFile(String filePath) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (List<Product>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loi doc file nhi phan: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /*
     * Dinh dang moi dong:
     * DIGITAL|id|name|category|price|isAvailable|fileSizeMB|downloadUrl
     * PHYSICAL|id|name|category|dimensions|color|price|stockQuantity|isAvailable|weightKg|shippingFee
     */
    @Override
    public void saveToTextFile(String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            for (Product p : products) {
                if (p instanceof DigitalProduct) {
                    DigitalProduct d = (DigitalProduct) p;
                    pw.println(String.join("|",
                            "DIGITAL",
                            d.getId(),
                            d.getName(),
                            d.getCategory(),
                            String.valueOf(d.getPrice()),
                            String.valueOf(d.getIsAvailable()),
                            String.valueOf(d.getFileSizeMB()),
                            d.getDownloadUrl()));
                } else if (p instanceof PhysicalProduct) {
                    PhysicalProduct ph = (PhysicalProduct) p;
                    pw.println(String.join("|",
                            "PHYSICAL",
                            ph.getId(),
                            ph.getName(),
                            ph.getCategory(),
                            ph.getDimensions(),
                            ph.getColor(),
                            String.valueOf(ph.getPrice()),
                            String.valueOf(ph.getStockQuantity()),
                            String.valueOf(ph.getIsAvailable()),
                            String.valueOf(ph.getWeightKg()),
                            String.valueOf(ph.getShippingFee())));
                }
            }
            System.out.println("Da luu file van ban: " + filePath);
        } catch (IOException e) {
            System.out.println("Loi ghi file van ban: " + e.getMessage());
        }
    }

    @Override
    public List<Product> loadFromTextFile(String filePath) {
        List<Product> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] f = line.split("\\|", -1);
                try {
                    if (f[0].equals("DIGITAL") && f.length == 8) {
                        result.add(new DigitalProduct(
                                f[1], f[2], f[3],
                                Double.parseDouble(f[4]),
                                Boolean.parseBoolean(f[5]),
                                Double.parseDouble(f[6]),
                                f[7]));
                    } else if (f[0].equals("PHYSICAL") && f.length == 11) {
                        result.add(new PhysicalProduct(
                                f[1], f[2], f[3], f[4], f[5],
                                Double.parseDouble(f[6]),
                                Integer.parseInt(f[7]),
                                Boolean.parseBoolean(f[8]),
                                Double.parseDouble(f[9]),
                                Double.parseDouble(f[10])));
                    } else {
                        System.out.println("Bo qua dong khong hop le: " + line);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Bo qua dong sai dinh dang so: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Loi doc file van ban: " + e.getMessage());
        }
        return result;
    }
}