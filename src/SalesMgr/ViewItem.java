package SalesMgr;

import Admin.*;
import Classes.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class ViewItem {
    private static JFrame parent;
    private static Font merriweather;
    private static Item current_item;

    public static void Loader(JFrame parent, Font merriweather) {
        ViewItem.parent = parent;
        ViewItem.merriweather = merriweather;
    }

    public static void UpdateItem(Item current_item) {
        ViewItem.current_item = current_item;
    }

    public static boolean ShowPage() {
        AtomicBoolean viewed = new AtomicBoolean(false);

        JDialog dialog = new JDialog(parent, "View Item Details", true);
        dialog.setSize(parent.getWidth() / 2, (int) (parent.getHeight() / 1.5));
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parent);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        int size_factor = 0;
        if (parent.getWidth() >= parent.getHeight()) {
            size_factor = parent.getHeight() / 40;
        } else {
            size_factor = parent.getWidth() / 30;
        }

        int base_size = size_factor;

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 0);
        JLabel title = new JLabel("View Item Details");
        title.setOpaque(false);
        title.setFont(merriweather.deriveFont(Font.BOLD, (float) (base_size * 1.3)));
        panel.add(title, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel itemid_label = new JLabel("Item ID:");
        itemid_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(itemid_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel itemid = new JLabel("    " + current_item.getItemID());
        itemid.setOpaque(true);
        itemid.setBackground(Color.WHITE);
        itemid.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        itemid.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(itemid, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel itemname_label = new JLabel("Item Name:");
        itemname_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(itemname_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel itemname = new JLabel("    " + current_item.getItemName());
        itemname.setOpaque(true);
        itemname.setBackground(Color.WHITE);
        itemname.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        itemname.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(itemname, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel unitprice_label = new JLabel("Unit Price:");
        unitprice_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(unitprice_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel unitprice = new JLabel("    RM " + String.format("%.2f", current_item.getUnitPrice()));
        unitprice.setOpaque(true);
        unitprice.setBackground(Color.WHITE);
        unitprice.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        unitprice.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(unitprice, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel unitcost_label = new JLabel("Unit Cost:");
        unitcost_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(unitcost_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel unitcost = new JLabel("    RM " + String.format("%.2f", current_item.getUnitCost()));
        unitcost.setOpaque(true);
        unitcost.setBackground(Color.WHITE);
        unitcost.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        unitcost.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(unitcost, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel stockcount_label = new JLabel("Stock Count:");
        stockcount_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(stockcount_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel stockcount = new JLabel("    " + current_item.getStockCount());
        stockcount.setOpaque(true);
        stockcount.setBackground(Color.WHITE);
        stockcount.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        stockcount.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(stockcount, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel threshold_label = new JLabel("Threshold:");
        threshold_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(threshold_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel threshold = new JLabel("    " + current_item.getThreshold());
        threshold.setOpaque(true);
        threshold.setBackground(Color.WHITE);
        threshold.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        threshold.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(threshold, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel category_label = new JLabel("Category:");
        category_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(category_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel category = new JLabel("    " + current_item.getCategory());
        category.setOpaque(true);
        category.setBackground(Color.WHITE);
        category.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        category.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(category, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 20, 10, 5);
        JLabel lastupdate_label = new JLabel("Last Update:");
        lastupdate_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(lastupdate_label, gbc);

        gbc.gridx = 1;
        gbc.insets =new Insets(0, 0, 10, 20);
        JLabel lastupdate = new JLabel("    " + current_item.getLastUpdate().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        lastupdate.setOpaque(true);
        lastupdate.setBackground(Color.WHITE);
        lastupdate.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209)));
        lastupdate.setFont(merriweather.deriveFont(Font.PLAIN, (float) base_size));
        panel.add(lastupdate, gbc);


        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints bgbc = new GridBagConstraints();

        bgbc.gridx = 0;
        bgbc.insets = new Insets(0, 10, 0, 10);
        CustomComponents.CustomButton close = new CustomComponents.CustomButton("Close",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(56, 53, 70), new Color(73, 69, 87),
                Main.transparent, 0, base_size, Main.transparent, false,
                5, false, null, 0, 0, 0);
        close.setPreferredSize(new Dimension(250, 38));
        close.addActionListener(e -> dialog.dispose());
        buttonPanel.add(close, bgbc);

        bgbc.gridx = 1;
        CustomComponents.CustomButton btnSupplier = new CustomComponents.CustomButton(" Related Supplier",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(209, 88, 128), new Color(237, 136, 172),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        btnSupplier.setPreferredSize(new Dimension(250, 38));
        btnSupplier.addActionListener(e -> {
            List<Item_Supplier> item_supplierList = new Item_Supplier().ListAllWithFilter(current_item.getItemID());
            StringBuilder sb = new StringBuilder();
            for (Item_Supplier it_spl : item_supplierList) {
                Supplier spl = new Supplier().GetObjectByID(it_spl.getSupplierID());
                sb.append(String.format(
                        "<html>" +
                                "<b>Supplier ID:</b> %s<br>" +
                                "<b>Supplier Name:</b> %s<br>" +
                                "<b>Contact Person:</b> %s<br><br>" +
                                "</html>",
                        spl.getSupplierID(), spl.getSupplierName(), spl.getContactPerson()));
            }
            CustomComponents.CustomOptionPane.showInfoDialog(
                    parent,
                    sb.toString(),
                    "Related Supplier Details",
                    new Color(100, 100, 100),
                    Color.WHITE,
                    new Color(170, 170, 170),
                    Color.WHITE
            );
        });
        buttonPanel.add(btnSupplier, bgbc);

        panel.add(buttonPanel, gbc);

        dialog.setContentPane(panel);
        dialog.setVisible(true);

        return viewed.get();
    }
}