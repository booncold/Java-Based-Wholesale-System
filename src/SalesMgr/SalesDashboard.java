package SalesMgr;

import Admin.*;
import Classes.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;


public class SalesDashboard {
    private static JFrame parent;
    private static Font merriweather, boldonse;
    private static JPanel content;
    private static User current_user;
    private static JLabel bsTitle;
    private static int indicator, base_size;
    private static CustomComponents.RoundedPanel item_panel, sup_panel, ds_panel, po_panel,pr_panel, best_seller_summary;
    private static BufferedImage icon_item, icon_supplier,icon_dailysales, icon_po, icon_pr;
    private static CustomComponents.ImageCell item_img, supplier_img, dailysales_img, po_img, pr_img;
    private static List<Item> allItems;
    private static List<Sales> allSales;
    private static List<Item_Sales> allItemSales;
    private static CustomComponents.CustomRoundChart best_sold_quantity;
    private static CustomComponents.CustomVaryingTextIcon bs_icon;


    public static void Loader(JFrame parent, Font merriweather, Font boldonse,
                              JPanel content, User current_user) {
        try {
            icon_item = ImageIO.read(new File("images/image_icon.png"));
            icon_supplier = ImageIO.read(new File("images/supplier_icon.png"));
            icon_dailysales = ImageIO.read(new File("images/dailysales_icon.png"));
            icon_po = ImageIO.read(new File("images/PO_icon.png"));
            icon_pr = ImageIO.read(new File("images/PR_icon.png"));


        } catch (IOException e) {
            e.getStackTrace();
        }
        SalesDashboard.parent = parent;
        SalesDashboard.merriweather = merriweather;
        SalesDashboard.boldonse = boldonse;
        SalesDashboard.content = content;
        SalesDashboard.current_user = current_user;
    }

    public static void ShowPage() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);
        item_panel = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        item_panel.setLayout(new GridBagLayout());
        content.add(item_panel, gbc);

        gbc.gridx = 1;
        sup_panel = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        sup_panel.setLayout(new GridBagLayout());
        content.add(sup_panel, gbc);

        gbc.gridx = 2;
        gbc.insets = new Insets(5, 0, 5, 0);
        ds_panel = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        ds_panel.setLayout(new GridBagLayout());
        content.add(ds_panel, gbc);

        gbc.gridx = 3;
        gbc.insets = new Insets(5, 5, 5, 5);
        po_panel = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        po_panel.setLayout(new GridBagLayout());
        content.add(po_panel, gbc);

        gbc.gridx = 4;
        gbc.insets = new Insets(5, 5, 5, 5);
        pr_panel = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        pr_panel.setLayout(new GridBagLayout());
        content.add(pr_panel, gbc);


        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 3.7;
        gbc.weighty = 0.8;
        gbc.gridwidth = 5;
        gbc.insets = new Insets(0, 0, 0, 0);
        JPanel bottom_panel = new JPanel(new GridBagLayout());
        bottom_panel.setOpaque(false);
        content.add(bottom_panel, gbc);

        allSales = new Sales().ListAll();
        allItemSales = new Item_Sales().ListAll();
        allItems = new Item().ListAll();

        String[] titles = new String[]{"SalesID", "SalesDate", "SalesMgrID", "ItemName", "SoldQuantity", "Revenue"};
        Object[][] data = new Object[allItemSales.size()][titles.length];
        int counter = 0;

        for (Sales sales : allSales) {
            java.util.List<Item_Sales> itemSalesList = new Item_Sales().ListAllWithType(sales.getSalesID());

            for (Item_Sales itemSale : itemSalesList) {
                String itemName = "";
                for (Item item : allItems) {
                    if (item.getItemID().equals(itemSale.getItemID())) {
                        itemName = item.getItemName();
                        break;
                    }
                }

                data[counter] = new Object[]{
                        sales.getSalesID(),
                        sales.getSalesDate().toString(),
                        sales.getSalesMgrID(),
                        itemName,
                        itemSale.getQuantity(),
                        itemSale.getAmount()
                };
                counter += 1;
            }
        }

        CustomComponents.CustomTable table_sales = new CustomComponents.CustomTable(
                titles, data,
                merriweather.deriveFont(Font.BOLD, 18),
                merriweather.deriveFont(Font.PLAIN, 16),
                Color.BLACK, Color.BLACK,
                Color.WHITE, new Color(212, 212, 212),
                1, 30
        );

        table_sales.setShowHorizontalLines(true);
        table_sales.setShowVerticalLines(true);
        table_sales.setGridColor(new Color(230, 230, 230));
        table_sales.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 1) {
                    SalesHome.indicator = 4;
                    SalesHome.PageChanger();
                }
            }
        });

        JScrollPane scrollPane1 = new CustomComponents.CustomScrollPane(
                false, 1, table_sales,
                6, new Color(202, 202, 202), Main.transparent,
                Main.transparent, Main.transparent, Main.transparent,
                new Color(170, 170, 170), Color.WHITE,
                new Color(140, 140, 140), new Color(110, 110, 110),
                Color.WHITE, Color.WHITE, 6
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 3.7;
        gbc.weighty = 0.7;
        gbc.insets = new Insets(0, 10, 5, 5);
        bottom_panel.add(scrollPane1, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.3;
        gbc.weighty = 1;
        gbc.insets = new Insets(0, 0, 5, 10);
        best_seller_summary = new CustomComponents.RoundedPanel(0, 5, 0, Color.WHITE, null);
        best_seller_summary.setLayout(new GridBagLayout());
        bottom_panel.add(best_seller_summary, gbc);

        GridBagConstraints igbc = new GridBagConstraints();
        igbc.gridx = 0;
        igbc.gridy = 0;
        igbc.weightx = 1;
        igbc.weighty = 1;
        igbc.gridwidth = 1;
        igbc.fill = GridBagConstraints.BOTH;
        igbc.insets = new Insets(-18, 0, 0, 0);

        float[] sizes = new float[]{base_size * 1.2f, base_size};
        String[] texts = new String[]{"   Top Five", "    Best-Selling Categories"};
        bs_icon = new CustomComponents.CustomVaryingTextIcon(sizes, texts, Color.BLACK, merriweather);
        bsTitle = new JLabel(bs_icon);
        bsTitle.setHorizontalAlignment(SwingConstants.LEFT);
        bsTitle.setFont(merriweather.deriveFont(Font.BOLD, base_size));
        best_seller_summary.add(bsTitle, igbc);

        List<Item> allItem = new Item().ListAll();
        List<String> categories = new ArrayList<>();
        List<Double> sold_quantities = new ArrayList<>();
        for (Item item: allItem) {
            if (!categories.contains(item.getCategory())) { categories.add(item.getCategory()); }
        }
        for (String category: categories) {
            double n = 0;
            for (Item item: allItem) {
                if (Objects.equals(item.getCategory(), category)) {
                    List<Item_Sales> related_sales = new Item_Sales().ListAllWithFilter(item.getItemID());
                    for (Item_Sales item_sales : related_sales) {
                        n += item_sales.getQuantity();
                    }
                }
            }
            sold_quantities.add(n);
        }

        class Pair {
            final double value;
            final String label;

            Pair(double value, String label) {
                this.value = value;
                this.label = label;
            }
        }
        List<Pair> pairs = new ArrayList<>();
        for (int i = 0; i < sold_quantities.size(); i++) {
            pairs.add(new Pair(sold_quantities.get(i), categories.get(i)));
        }
        pairs.sort((a, b) -> Double.compare(b.value, a.value));
        List<Double> sortedValues = new ArrayList<>();
        List<String> sortedLabels = new ArrayList<>();
        for (Pair p : pairs) {
            if (p.value > 0) {
                sortedValues.add(p.value);
                sortedLabels.add(p.label);
            }
        }
        List<Double> result1 = new ArrayList<>();
        List<String> result2 = new ArrayList<>();
        double remainingSum = 0;
        for (int i = 0; i < sortedValues.size(); i++) {
            if (i < 5) {
                result1.add(sortedValues.get(i));
                result2.add("Category: " + sortedLabels.get(i) + "\nSold Quantity: ");
            } else {
                remainingSum += sortedValues.get(i);
            }
        }
        if (remainingSum > 0) {
            result1.add(remainingSum);
            result2.add("Category: All of the others\nSold Quantity: ");
        }
        if (result1.isEmpty()) {
            result1.add(0d);
            result2.add("Category: None\nSold Quantity: ");
        }
        Color[] colors2 = {
                new Color(168, 0, 56),
                new Color(191, 30, 84),
                new Color(207, 63, 112),
                new Color(223, 99, 141),
                new Color(234, 139, 171),
                new Color(166, 166, 166),
        };
        igbc.gridy = 1;
        igbc.weighty = 6;
        igbc.insets = new Insets(0, 20, 20, 20);
        best_sold_quantity = new CustomComponents.CustomRoundChart(
                result1, colors2, Color.WHITE, Color.WHITE, merriweather,
                0, 0, 0.66, 1, result2
        );
        best_seller_summary.add(best_sold_quantity, igbc);

        igbc.gridy = 2;
        igbc.weighty = 1;
        igbc.insets = new Insets(0, 10, 5, 10);
        JPanel data_panel = new JPanel(new GridBagLayout());
        data_panel.setOpaque(false);
        best_seller_summary.add(data_panel, igbc);
        if (!sortedLabels.isEmpty()) {
            CustomComponents.CustomDataSeriesIcon cat1 = new CustomComponents.CustomDataSeriesIcon(
                    20, colors2[0],
                    Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                    sortedLabels.getFirst()
            );

            igbc.gridx = 0;
            igbc.gridy = 0;
            igbc.weighty = 1;
            JLabel c_lab1 = new JLabel(cat1);
            data_panel.add(c_lab1, igbc);

            if (sortedLabels.size() > 1) {
                CustomComponents.CustomDataSeriesIcon cat2 = new CustomComponents.CustomDataSeriesIcon(
                        20, colors2[1],
                        Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                        sortedLabels.get(1)
                );

                igbc.gridx = 1;
                JLabel c_lab2 = new JLabel(cat2);
                data_panel.add(c_lab2, igbc);

                if (sortedLabels.size() > 2) {
                    CustomComponents.CustomDataSeriesIcon cat3 = new CustomComponents.CustomDataSeriesIcon(
                            20, colors2[2],
                            Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                            sortedLabels.get(2)
                    );

                    igbc.gridx = 0;
                    igbc.gridy = 1;
                    JLabel c_lab3 = new JLabel(cat3);
                    data_panel.add(c_lab3, igbc);

                    if (sortedLabels.size() > 3) {
                        CustomComponents.CustomDataSeriesIcon cat4 = new CustomComponents.CustomDataSeriesIcon(
                                20, colors2[3],
                                Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                                sortedLabels.get(3)
                        );

                        igbc.gridx = 1;
                        JLabel c_lab4 = new JLabel(cat4);
                        data_panel.add(c_lab4, igbc);

                        if (sortedLabels.size() > 4) {
                            CustomComponents.CustomDataSeriesIcon cat5 = new CustomComponents.CustomDataSeriesIcon(
                                    20, colors2[4],
                                    Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                                    sortedLabels.get(4)
                            );

                            igbc.gridx = 0;
                            igbc.gridy = 2;
                            JLabel c_lab5 = new JLabel(cat5);
                            data_panel.add(c_lab5, igbc);

                            if (sortedLabels.size() > 1) {
                                CustomComponents.CustomDataSeriesIcon other = new CustomComponents.CustomDataSeriesIcon(
                                        20, colors2[5],
                                        Color.WHITE, merriweather.deriveFont(Font.PLAIN, 12),
                                        "All of the others"
                                );

                                igbc.gridx = 1;
                                JLabel other_lab = new JLabel(other);
                                data_panel.add(other_lab, igbc);
                            }
                        }
                    }
                }
            }
        }

        GridBagConstraints itgbc = new GridBagConstraints();
        itgbc.gridx = 0;
        itgbc.gridy = 0;
        itgbc.weightx = 1;
        itgbc.weighty = 1;
        itgbc.fill = GridBagConstraints.BOTH;
        item_img = new CustomComponents.ImageCell(icon_item, 1.4, 5);
        item_panel.add(item_img, itgbc);

        itgbc.gridy = 1;
        itgbc.weighty = 0;
        itgbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton btnItem = new CustomComponents.CustomButton(
                "Items", merriweather, Color.WHITE, Color.WHITE,
                new Color(225, 108, 150), new Color(225, 153, 179), null, 0, 16,
                Main.transparent, false, 5, false, null, 0, 0, 0);
        btnItem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnItem.addActionListener(_ -> {
            SalesHome.indicator = 2;
            SalesHome.PageChanger();
        });
        item_panel.add(btnItem, itgbc);

        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.gridx = 0;
        sgbc.gridy = 0;
        sgbc.weightx = 1;
        sgbc.weighty = 1;
        sgbc.fill = GridBagConstraints.BOTH;
        supplier_img = new CustomComponents.ImageCell(icon_supplier, 1.5, 5);
        sup_panel.add(supplier_img, sgbc);

        sgbc.gridy = 1;
        sgbc.weighty = 0;
        sgbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton btnSupplier = new CustomComponents.CustomButton(
                "Suppliers", merriweather, Color.WHITE, Color.WHITE,
                new Color(255, 49, 134), new Color(248, 105, 163), null, 0, 16,
                Main.transparent, false, 5, false, null, 0, 0, 0);
        btnSupplier.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSupplier.addActionListener(_ -> {
            SalesHome.indicator = 3;
            SalesHome.PageChanger();
        });
        sup_panel.add(btnSupplier, sgbc);

        GridBagConstraints dgbc = new GridBagConstraints();
        dgbc.gridx = 0;
        dgbc.gridy = 0;
        dgbc.weightx = 1;
        dgbc.weighty = 1;
        dgbc.fill = GridBagConstraints.BOTH;
        dailysales_img = new CustomComponents.ImageCell(icon_dailysales, 1.5, 5);
        ds_panel.add(dailysales_img, dgbc);

        dgbc.gridy = 1;
        dgbc.weighty = 0;
        dgbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton btnSales = new CustomComponents.CustomButton(
                "Daily Sales", merriweather, Color.WHITE, Color.WHITE,
                new Color(255, 114, 92), new Color(249, 155, 140), null, 0, 16,
                Main.transparent, false, 5, false, null, 0, 0, 0);
        btnSales.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSales.addActionListener(_ -> {
            SalesHome.indicator = 4;
            SalesHome.PageChanger();
        });
        ds_panel.add(btnSales, dgbc);

        GridBagConstraints pgbc = new GridBagConstraints();
        pgbc.gridx = 0;
        pgbc.gridy = 0;
        pgbc.weightx = 1;
        pgbc.weighty = 1;
        pgbc.fill = GridBagConstraints.BOTH;
        po_img = new CustomComponents.ImageCell(icon_po, 1.3, 5);
        po_panel.add(po_img, pgbc);

        pgbc.gridy = 1;
        pgbc.weighty = 0;
        pgbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton btnPO = new CustomComponents.CustomButton(
                "Purchase Order", merriweather, Color.WHITE, Color.WHITE,
                new Color(255, 180, 55), new Color(254, 210, 137), null, 0, 16,
                Main.transparent, false, 5, false, null, 0, 0, 0);
        btnPO.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPO.addActionListener(_ -> {
            SalesHome.indicator = 6;
            SalesHome.PageChanger();
        });
        po_panel.add(btnPO, pgbc);

        GridBagConstraints prgbc = new GridBagConstraints();
        prgbc.gridx = 0;
        prgbc.gridy = 0;
        prgbc.weightx = 1;
        prgbc.weighty = 1;
        prgbc.fill = GridBagConstraints.BOTH;
        pr_img = new CustomComponents.ImageCell(icon_pr, 1.3, 5);
        pr_panel.add(pr_img, prgbc);

        prgbc.gridy = 1;
        prgbc.weighty = 0;
        prgbc.insets = new Insets(10, 10, 10, 10);
        CustomComponents.CustomButton btnPR = new CustomComponents.CustomButton(
                "Purchase Request", merriweather, Color.WHITE, Color.WHITE,
                new Color(255, 143, 143), new Color(248, 171, 171), null, 0, 16,
                Main.transparent, false, 5, false, null, 0, 0, 0);
        btnPR.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPR.addActionListener(_ -> {
            SalesHome.indicator = 5;
            SalesHome.PageChanger();
        });
        pr_panel.add(btnPR, prgbc);

    }

    public static void UpdateComponentSize(int base_size) {
        item_panel.setBorder(BorderFactory.createEmptyBorder(
                item_panel.GetShadowSize(), item_panel.GetShadowSize(), item_panel.GetShadowSize(), item_panel.GetShadowSize()
        ));
        sup_panel.setBorder(BorderFactory.createEmptyBorder(
                sup_panel.GetShadowSize(), sup_panel.GetShadowSize(), sup_panel.GetShadowSize(), sup_panel.GetShadowSize()
        ));
        ds_panel.setBorder(BorderFactory.createEmptyBorder(
                ds_panel.GetShadowSize(), ds_panel.GetShadowSize(), ds_panel.GetShadowSize(), ds_panel.GetShadowSize()
        ));
        po_panel.setBorder(BorderFactory.createEmptyBorder(
                po_panel.GetShadowSize(), po_panel.GetShadowSize(), po_panel.GetShadowSize(), po_panel.GetShadowSize()
        ));
        pr_panel.setBorder(BorderFactory.createEmptyBorder(
                pr_panel.GetShadowSize(), pr_panel.GetShadowSize(), pr_panel.GetShadowSize(), pr_panel.GetShadowSize()
        ));
        best_seller_summary.setBorder(BorderFactory.createEmptyBorder(
                best_seller_summary.GetShadowSize(), best_seller_summary.GetShadowSize(), best_seller_summary.GetShadowSize(), best_seller_summary.GetShadowSize()
        ));

        bs_icon.UpdateSize(new float[]{base_size * 1.5f, base_size * 1.2f});
        bsTitle.setIcon(bs_icon);

        item_panel.repaint();
        sup_panel.repaint();
        ds_panel.repaint();
        po_panel.repaint();
        pr_panel.repaint();
        best_seller_summary.repaint();

        item_img.setPreferredSize(new Dimension(base_size * 5, base_size * 5));
        supplier_img.setPreferredSize(new Dimension(base_size * 5, base_size * 5));
        dailysales_img.setPreferredSize(new Dimension(base_size * 5, base_size * 5));
        po_img.setPreferredSize(new Dimension(base_size * 5, base_size * 5));
        pr_img.setPreferredSize(new Dimension(base_size * 5, base_size * 5));

        best_sold_quantity.setPreferredSize(new Dimension(base_size * 5, base_size * 5));

        bs_icon.UpdateSize(new float[]{base_size * 1.5f, base_size * 1.2f});
        bsTitle.setIcon(bs_icon);

        for (JPanel panel : new JPanel[]{item_panel, sup_panel, ds_panel, po_panel, pr_panel}) {
            for (Component comp : panel.getComponents()) {
                if (comp instanceof CustomComponents.CustomButton btn) {
                    btn.setFont(merriweather.deriveFont(Font.PLAIN, base_size));
                    btn.UpdateCustomButton(0, base_size, null, 0);
                }
            }
        }
    }
}
