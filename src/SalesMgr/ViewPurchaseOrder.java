package SalesMgr;

import Admin.*;
import Classes.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class ViewPurchaseOrder {
    private static JFrame parent;
    private static Font merriweather, boldonse;
    private static JPanel content;
    public static PurchaseOrder current_po;

    public static void Loader(JFrame parent, Font merriweather, JPanel content) {
        ViewPurchaseOrder.parent = parent;
        ViewPurchaseOrder.merriweather = merriweather;
        ViewPurchaseOrder.content = content;
    }

    public static void UpdatePurchaseOrder(PurchaseOrder purchaseOrder) {
        ViewPurchaseOrder.current_po = purchaseOrder;
    }

    public static void ShowPage() {
        JDialog dialog = new JDialog(parent, "View Purchase Order", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(parent.getWidth() / 2, (int) (parent.getHeight() / 1.5));
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parent);

        int base_size = Math.min(parent.getWidth(), parent.getHeight()) / 40;

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;

        String[] labels = {
                "Purchase Order ID:", "Item ID:", "Supplier ID:", "Quantity:",
                "Order Date:", "Manager ID:", "Status:"
        };

        String[] values = {
                current_po.getPurchaseOrderID(),
                current_po.getItemID(),
                current_po.getSupplierID(),
                String.valueOf(current_po.getPurchaseQuantity()),
                String.valueOf(current_po.getOrderDate()),
                current_po.getPurchaseMgrID(),
                (current_po.getOrderDate().isBefore(LocalDate.now()) && current_po.getStatus().equals("Pending")) ?
                        "Overdue" : current_po.getStatus()
        };

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 0);
        JLabel title = new JLabel("Details of Purchase Order");
        title.setFont(merriweather.deriveFont(Font.BOLD, (float) (base_size * 1.3)));
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.weighty = 1;
        gbc.insets = new Insets(0, 10, 10, 0);

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i + 1;
            JLabel label = new JLabel(labels[i]);
            label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
            panel.add(label, gbc);

            gbc.gridx = 1;
            JLabel value = new JLabel("    " + values[i]);
            value.setOpaque(true);
            value.setBackground(Color.WHITE);
            value.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
            value.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
            gbc.insets = new Insets(0, 0, 10, 10);
            panel.add(value, gbc);
            gbc.insets = new Insets(0, 10, 10, 0);
        }

        gbc.gridx = 0;
        gbc.gridy = labels.length + 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton close = new CustomComponents.CustomButton("Close",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(56, 53, 70), new Color(73, 69, 87),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        close.addActionListener(_ -> dialog.dispose());
        panel.add(close, gbc);

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
}
