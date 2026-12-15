package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import models.DigitalProduct;
import models.PhysicalProduct;
import models.Product;

public class AddProductDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    private JComboBox<String> cbType;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtCategory;
    private JTextField txtPrice;
    private JCheckBox chkAvailable;

    private CardLayout detailLayout;
    private JPanel detailCards;

    private JTextField txtSize;
    private JTextField txtUrl;

    private JTextField txtDim;
    private JTextField txtColor;
    private JTextField txtStock;
    private JTextField txtWeight;
    private JTextField txtShip;

    private JLabel lblError;
    private Product resultProduct;

    public AddProductDialog(JFrame owner) {
        super(owner, "Thêm sản phẩm mới", true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        initComponents();
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        String[] types = {"DIGITAL", "PHYSICAL"};
        cbType = new JComboBox<>(types);

        txtId = new JTextField();
        txtName = new JTextField();
        txtCategory = new JTextField();
        txtPrice = new JTextField();
        chkAvailable = new JCheckBox("Còn hàng", true);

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

        detailLayout = new CardLayout();
        detailCards = new JPanel(detailLayout);

        txtSize = new JTextField();
        txtUrl = new JTextField();
        JPanel digitalPanel = new JPanel(new GridLayout(0, 2, 6, 6));
        digitalPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm số (Digital)"));
        digitalPanel.add(new JLabel("Dung lượng (MB):"));
        digitalPanel.add(txtSize);
        digitalPanel.add(new JLabel("Đường dẫn tải:"));
        digitalPanel.add(txtUrl);

        txtDim = new JTextField();
        txtColor = new JTextField();
        txtStock = new JTextField();
        txtWeight = new JTextField();
        txtShip = new JTextField();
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

        lblError = new JLabel(" ");
        lblError.setForeground(new Color(180, 0, 0));

        JPanel errorPanel = new JPanel(new BorderLayout());
        errorPanel.setBorder(BorderFactory.createEmptyBorder(4, 0, 4, 0));
        errorPanel.add(lblError, BorderLayout.CENTER);

        JPanel centerStack = new JPanel(new BorderLayout(4, 4));
        centerStack.add(detailCards, BorderLayout.CENTER);
        centerStack.add(errorPanel, BorderLayout.SOUTH);

        JButton btnConfirm = new JButton("Thêm");
        JButton btnCancel = new JButton("Hủy");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnConfirm);

        JPanel form = new JPanel(new BorderLayout(8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        form.add(commonPanel, BorderLayout.NORTH);
        form.add(centerStack, BorderLayout.CENTER);
        form.add(buttonPanel, BorderLayout.SOUTH);

        btnCancel.addActionListener(e -> {
            resultProduct = null;
            dispose();
        });

        btnConfirm.addActionListener(e -> onConfirm());

        setContentPane(form);
    }

    private void onConfirm() {
        try {
            String id = requireNonEmpty(txtId.getText(), "Mã sản phẩm");
            String name = requireNonEmpty(txtName.getText(), "Tên sản phẩm");
            String category = requireNonEmpty(txtCategory.getText(), "Danh mục");
            double price = parseNonNegativeDouble(txtPrice.getText(), "Giá gốc");
            boolean available = chkAvailable.isSelected();
            String selectedType = (String) cbType.getSelectedItem();

            Product p;
            if ("DIGITAL".equals(selectedType)) {
                double size = parseNonNegativeDouble(txtSize.getText(), "Dung lượng (MB)");
                String url = requireNonEmpty(txtUrl.getText(), "Đường dẫn tải");
                p = new DigitalProduct(id, name, category, price, available, size, url);
            } else {
                String dim = requireNonEmpty(txtDim.getText(), "Kích thước");
                String color = requireNonEmpty(txtColor.getText(), "Màu sắc");
                int stock = parseNonNegativeInt(txtStock.getText(), "Số lượng tồn");
                double weight = parseNonNegativeDouble(txtWeight.getText(), "Cân nặng (kg)");
                double ship = parseNonNegativeDouble(txtShip.getText(), "Phí vận chuyển");
                p = new PhysicalProduct(id, name, category, dim, color, price, stock, available, weight, ship);
            }

            lblError.setText(" ");
            resultProduct = p;
            dispose();
        } catch (IllegalArgumentException ex) {
            lblError.setText("Lỗi: " + ex.getMessage());
            pack();
            setLocationRelativeTo(getOwner());
        } catch (Exception ex) {
            lblError.setText("Lỗi: " + ex.getMessage());
            pack();
            setLocationRelativeTo(getOwner());
        }
    }

    public Product showDialog() {
        resultProduct = null;
        setVisible(true);
        return resultProduct;
    }

    private String requireNonEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " không được để trống.");
        }
        return value.trim();
    }

    private double parseNonNegativeDouble(String text, String fieldName) {
        String cleaned = requireNonEmpty(text, fieldName);
        double val;
        try {
            val = Double.parseDouble(cleaned);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " phải là số hợp lệ.");
        }
        if (Double.isNaN(val) || Double.isInfinite(val) || val < 0) {
            throw new IllegalArgumentException(fieldName + " phải là số >= 0.");
        }
        return val;
    }

    private int parseNonNegativeInt(String text, String fieldName) {
        String cleaned = requireNonEmpty(text, fieldName);
        int val;
        try {
            val = Integer.parseInt(cleaned);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên hợp lệ.");
        }
        if (val < 0) {
            throw new IllegalArgumentException(fieldName + " phải là số nguyên >= 0.");
        }
        return val;
    }
}