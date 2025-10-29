package SalesMgr;

import Admin.*;
import Classes.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.List;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;

public class DeleteDailySales {
    private static JFrame parent;
    private static Font merriweather, boldonse;
    private static JPanel content;
    private static List<Item_Sales> itemSalesList;

    public static void Loader(JFrame parent, Font merriweather, Font boldonse, JPanel content) {
        DeleteDailySales.parent = parent;
        DeleteDailySales.merriweather = merriweather;
        DeleteDailySales.boldonse = boldonse;
        DeleteDailySales.content = content;
    }

    public static void UpdateSales(List<Item_Sales> itemSalesList) {
        DeleteDailySales.itemSalesList = itemSalesList;
    }

    public static boolean ShowPage() {
        AtomicBoolean delete_or_not = new AtomicBoolean(false);
        JDialog dialog = new JDialog(parent, "Delete Sales Records", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(parent.getWidth() / 2, (int) (parent.getHeight() / 1.8));
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parent);

        int size_factor = (parent.getWidth() >= parent.getHeight()) ? parent.getHeight() / 40 : parent.getWidth() / 30;
        int base_size = size_factor;

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(10, 10, 0, 10);
        JLabel title = new JLabel("Please confirm to delete the following daily sales records:");
        title.setOpaque(false);
        title.setFont(merriweather.deriveFont(Font.BOLD, (float) (base_size * 1.3)));
        panel.add(title, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 10, 10, 10);
        gbc.gridwidth = 3;
        gbc.gridheight = 1;
        gbc.weightx = 1;
        gbc.weighty = 5;
        gbc.fill = GridBagConstraints.BOTH;
        List<String> data = new ArrayList<>();
        int counter = 1;
        for (Item_Sales item_sales : itemSalesList) {
            data.add(String.format("%d. Sales ID: %s", counter, item_sales.getSalesID()));
            data.add(String.format("    Sales Date: %s", new Sales().GetObjectByID(item_sales.getSalesID()).getSalesDate()));
            data.add(String.format("    Manager ID: %s", new Sales().GetObjectByID(item_sales.getSalesID()).getSalesMgrID()));
            data.add(String.format("    Item Name: %s", new Item().GetObjectByID(item_sales.getItemID()).getItemName()));
            data.add(String.format("    Quantity: %d", item_sales.getQuantity()));
            data.add(String.format("    Revenue: %.2f", item_sales.getAmount()));
            counter++;
        }

        CustomComponents.CustomList<String> list = new CustomComponents.CustomList<>(data, 1, base_size,
                merriweather.deriveFont(Font.PLAIN),
                Color.BLACK, Color.BLACK,
                Color.WHITE, new Color(212, 212, 212));

        CustomComponents.CustomScrollPane scrollPane = new CustomComponents.CustomScrollPane(false, 1, list,
                6, new Color(202, 202, 202), Main.transparent,
                Main.transparent, Main.transparent, Main.transparent,
                new Color(170, 170, 170), Color.WHITE,
                new Color(140, 140, 140), new Color(110, 110, 110),
                Color.WHITE, Color.WHITE, 6);

        panel.add(scrollPane, gbc);

        gbc.gridy = 2;
        gbc.weighty = 0.5;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 10, 10, 0);
        gbc.fill = GridBagConstraints.BOTH;
        CustomComponents.CustomButton cancel = new CustomComponents.CustomButton("Cancel",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(56, 53, 70), new Color(73, 69, 87),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        panel.add(cancel, gbc);

        gbc.gridx = 1;
        panel.add(new JLabel(""), gbc);

        gbc.gridx = 2;
        gbc.insets = new Insets(0, 0, 10, 10);
        CustomComponents.CustomButton delete = new CustomComponents.CustomButton("Delete Sales (" + itemSalesList.size() + ")",
                merriweather.deriveFont(Font.PLAIN), new Color(255, 255, 255), new Color(255, 255, 255),
                new Color(159, 4, 4), new Color(161, 40, 40),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        panel.add(delete, gbc);

        cancel.addActionListener(_ -> dialog.dispose());

        delete.addActionListener(_ -> {
            boolean proceed = CustomComponents.CustomOptionPane.showConfirmDialog(
                    parent, "Confirm to delete?", "Confirmation",
                    new Color(159, 4, 4), Color.WHITE,
                    new Color(161, 40, 40), Color.WHITE,
                    new Color(56, 53, 70), Color.WHITE,
                    new Color(73, 69, 87), Color.WHITE,
                    false
            );
            if (proceed) {
                for (Item_Sales it_sls : itemSalesList) {
                    new Item_Sales().Remove(it_sls);
                    Item item = new Item().GetObjectByID(it_sls.getItemID());
                    item.setStockCount(item.getStockCount() + it_sls.getQuantity());
                    new Item().Modify(item.getItemID(), item);
                }
                for (Item_Sales it_sls : itemSalesList) {
                    List<Item_Sales> other_data = new Item_Sales().ListAllWithType(it_sls.getSalesID());
                    if (other_data.isEmpty()) {
                        new Sales().Remove(new Sales().GetObjectByID(it_sls.getSalesID()));
                    }
                }
                delete_or_not.set(true);
            }
            dialog.dispose();
        });

        dialog.setContentPane(panel);
        dialog.setVisible(true);
        SwingUtilities.invokeLater(title::requestFocusInWindow);

        return delete_or_not.get();
    }
}
