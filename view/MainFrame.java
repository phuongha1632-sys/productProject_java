package view;

import controller.Management;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.File;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import models.DigitalProduct;
import models.PhysicalProduct;
import models.Product;

public class MainFrame extends JFrame {
    private final Management manager = new Management();
    private final DefaultTableModel tableModel;
    private final JTable table;

    public MainFrame() {
        super("Quản Lý Sản Phẩm - Java Swing");
        setSize(980, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        String[] columns = {
            "Loại", "Mã SP", "Tên sản phẩm", "Danh mục", "Giá gốc", "Tổng tiền", "Còn hàng", "Chi tiết riêng"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton btnAdd = new JButton("Thêm sản phẩm");
        JButton btnFind = new JButton("Tìm theo mã");
        JButton btnDelete = new JButton("Xóa theo mã");
        JButton btnRefresh = new JButton("Làm mới bảng");

        topPanel.add(btnAdd);
        topPanel.add(btnFind);
        topPanel.add(btnDelete);
        topPanel.add(btnRefresh);
        add(topPanel, BorderLayout.NORTH);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        JButton btnSaveBin = new JButton("Lưu .dat");
        JButton btnLoadBin = new JButton("Đọc .dat");
        JButton btnSaveTxt = new JButton("Lưu .txt");
        JButton btnLoadTxt = new JButton("Đọc .txt");

        bottomPanel.add(btnSaveBin);
        bottomPanel.add(btnLoadBin);
        bottomPanel.add(btnSaveTxt);
        bottomPanel.add(btnLoadTxt);
        add(bottomPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> showAddProductDialog());
        btnFind.addActionListener(e -> findById());
        btnDelete.addActionListener(e -> deleteById());
        btnRefresh.addActionListener(e -> reloadTable(manager.getProducts()));

        btnSaveBin.addActionListener(e -> {
            File file = chooseFile(true, "Lưu file nhị phân");
            if (file != null) {
                manager.saveToBinaryFile(file.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Đã lưu file .dat thành công.");
            }
        });

        btnLoadBin.addActionListener(e -> {
            File file = chooseFile(false, "Chọn file nhị phân");
            if (file != null) {
                List<Product> loaded = manager.loadFromBinaryFile(file.getAbsolutePath());
                manager.createNewList(loaded);
                reloadTable(manager.getProducts());
            }
        });

        btnSaveTxt.addActionListener(e -> {
            File file = chooseFile(true, "Lưu file văn bản");
            if (file != null) {
                manager.saveToTextFile(file.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Đã lưu file .txt thành công.");
            }
        });

        btnLoadTxt.addActionListener(e -> {
            File file = chooseFile(false, "Chọn file văn bản");
            if (file != null) {
                List<Product> loaded = manager.loadFromTextFile(file.getAbsolutePath());
                manager.createNewList(loaded);
                reloadTable(manager.getProducts());
            }
        });
    }

    private void showAddProductDialog() {
        String[] types = {"DIGITAL", "PHYSICAL"};
        JComboBox<String> cbType = new JComboBox<>(types);

        // Trường chung của Product
        JTextField txtId = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtCategory = new JTextField();
        JTextField txtPrice = new JTextField();
        JCheckBox chkAvailable = new JCheckBox("Còn hàng", true);

        JPanel commonPanel = new JPanel(new GridLayout(0, 2, 6, 6));
        commonPanel.add(new JLabel("Loại sản phẩm:"));
        commonPanel.add(cbType);
        commonPanel.add(new JLabel("Mã sản phẩm:"));
        commonPanel.add(txtId);
        commonPanel.add(new JLabel("Tên sản phẩm:"));
        commonPanel.add(txtName);
        commonPanel.add(new JLabel("Danh mục:"));
        commonPanel.add(txtCategory);
        commonPanel.add(new JLabel("Giá gốc:"));
        commonPanel.add(txtPrice);
        commonPanel.add(new JLabel("Trạng thái:"));
        commonPanel.add(chkAvailable);

        // Vùng động phía dưới theo từng loại sản phẩm
        CardLayout detailLayout = new CardLayout();
        JPanel detailCards = new JPanel(detailLayout);

        // Panel riêng cho DIGITAL
        JTextField txtSize = new JTextField();
        JTextField txtUrl = new JTextField();
        JPanel digitalPanel = new JPanel(new GridLayout(0, 2, 6, 6));
        digitalPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm số (Digital)"));
        digitalPanel.add(new JLabel("Dung lượng (MB):"));
        digitalPanel.add(txtSize);
        digitalPanel.add(new JLabel("Đường dẫn tải:"));
        digitalPanel.add(txtUrl);

        // Panel riêng cho PHYSICAL
        JTextField txtDim = new JTextField();
        JTextField txtColor = new JTextField();
        JTextField txtStock = new JTextField();
        JTextField txtWeight = new JTextField();
        JTextField txtShip = new JTextField();
        JPanel physicalPanel = new JPanel(new GridLayout(0, 2, 6, 6));
        physicalPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm vật lý (Physical)"));
        physicalPanel.add(new JLabel("Kích thước:"));
        physicalPanel.add(txtDim);
        physicalPanel.add(new JLabel("Màu sắc:"));
        physicalPanel.add(txtColor);
        physicalPanel.add(new JLabel("Số lượng tồn:"));
        physicalPanel.add(txtStock);
        physicalPanel.add(new JLabel("Cân nặng (kg):"));
        physicalPanel.add(txtWeight);
        physicalPanel.add(new JLabel("Phí vận chuyển:"));
        physicalPanel.add(txtShip);

        detailCards.add(digitalPanel, "DIGITAL");
        detailCards.add(physicalPanel, "PHYSICAL");

        cbType.addActionListener(e -> {
            String selected = (String) cbType.getSelectedItem();
            detailLayout.show(detailCards, selected);
        });
        detailLayout.show(detailCards, "DIGITAL");

        JPanel form = new JPanel(new BorderLayout(8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        form.add(commonPanel, BorderLayout.NORTH);
        form.add(detailCards, BorderLayout.CENTER);

        Object[] options = {"Thêm", "Hủy"};
        int result = JOptionPane.showOptionDialog(
                this,
                form,
                "Thêm sản phẩm mới",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );
        if (result != 0) return;

        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String category = txtCategory.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            boolean available = chkAvailable.isSelected();
            String selectedType = (String) cbType.getSelectedItem();

            Product p;
            if ("DIGITAL".equals(selectedType)) {
                double size = Double.parseDouble(txtSize.getText().trim());
                String url = txtUrl.getText().trim();
                p = new DigitalProduct(id, name, category, price, available, size, url);
            } else {
                String dim = txtDim.getText().trim();
                String color = txtColor.getText().trim();
                int stock = Integer.parseInt(txtStock.getText().trim());
                double weight = Double.parseDouble(txtWeight.getText().trim());
                double ship = Double.parseDouble(txtShip.getText().trim());
                p = new PhysicalProduct(id, name, category, dim, color, price, stock, available, weight, ship);
            }

            manager.addItem(p);
            reloadTable(manager.getProducts());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Dữ liệu không hợp lệ: " + ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteById() {
        String id = JOptionPane.showInputDialog(this, "Nhập mã sản phẩm cần xóa:");
        if (id != null && !id.trim().isEmpty()) {
            boolean removed = manager.removeById(id.trim());
            JOptionPane.showMessageDialog(this, removed ? "Đã xóa sản phẩm." : "Không tìm thấy mã sản phẩm.");
            reloadTable(manager.getProducts());
        }
    }

    private void findById() {
        String id = JOptionPane.showInputDialog(this, "Nhập mã sản phẩm cần tìm:");
        if (id != null && !id.trim().isEmpty()) {
            Product found = manager.findById(id.trim());
            if (found != null) {
                JOptionPane.showMessageDialog(this, found.displayInfo(), "Thông tin sản phẩm", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy sản phẩm.");
            }
        }
    }

    private File chooseFile(boolean save, String title) {
        JFileChooser chooser = new JFileChooser(".");
        chooser.setDialogTitle(title);
        int option = save ? chooser.showSaveDialog(this) : chooser.showOpenDialog(this);
        return option == JFileChooser.APPROVE_OPTION ? chooser.getSelectedFile() : null;
    }

    private void reloadTable(List<Product> list) {
        tableModel.setRowCount(0);
        if (list == null) return;
        for (Product p : list) {
            String type = (p instanceof DigitalProduct) ? "DIGITAL" : "PHYSICAL";
            String statusText = p.getIsAvailable() ? "Còn hàng" : "Hết hàng";
            String detail;
            double total = 0;
            try {
                total = p.calculateTotalPrice();
            } catch (Exception ignored) {
            }

            if (p instanceof DigitalProduct d) {
                detail = d.getFileSizeMB() + " MB | " + d.getDownloadUrl();
            } else if (p instanceof PhysicalProduct ph) {
                detail = ph.getDimensions() + ", " + ph.getColor() + ", Tồn: " + ph.getStockQuantity()
                        + ", " + ph.getWeightKg() + "kg, Phí ship: " + ph.getShippingFee();
            } else {
                detail = "";
            }

            tableModel.addRow(new Object[]{
                type,
                p.getId(),
                p.getName(),
                p.getCategory(),
                p.getPrice(),
                total,
                statusText,
                detail
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}