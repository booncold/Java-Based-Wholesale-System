package SalesMgr;
import Admin.*;
import Classes.*;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.Font;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextAttribute;
import java.time.LocalDate;
import java.util.Map;
import java.util.List;
import java.util.Objects;

public class AddDailySales {
    private static JFrame parent;
    private static Font merriweather, boldonse;
    private static JPanel content;
    private static User current_user;
    private static Item past, future;;
    private static CustomComponents.EmptyTextField itemname,quantity, amount;

    public static void Loader(JFrame parent, Font merriweather, Font boldonse, JPanel content, User current_user) {
        AddDailySales.parent = parent;
        AddDailySales.merriweather = merriweather;
        AddDailySales.boldonse = boldonse;
        AddDailySales.content = content;
        AddDailySales.current_user = current_user;
    }

    public static void ShowPage() {
        JDialog dialog = new JDialog(parent, "Add Daily Sales Entry", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(600, 400);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(parent);

        int size_factor = 0;
        if (parent.getWidth() >= parent.getHeight()) {
            size_factor = parent.getHeight() / 40;
        } else {
            size_factor = parent.getWidth() / 30;
        }

        int base_size = size_factor;

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        JLabel title = new JLabel("Add Daily Sales Entry");
        title.setOpaque(false);
        title.setFont(merriweather.deriveFont(Font.BOLD, (float) (base_size * 1.3)));
        panel.add(title, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel name_label = new JLabel("Item Name:");
        name_label.setOpaque(false);
        name_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(name_label, gbc);

        gbc.gridy = 2;
        JLabel quantity_label = new JLabel("Sold Quantity:");
        quantity_label.setOpaque(false);
        quantity_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(quantity_label, gbc);

        gbc.gridy = 3;
        JLabel unitPrice_label =  new JLabel("Unit Price:");
        unitPrice_label.setOpaque(false);
        unitPrice_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(unitPrice_label, gbc);

        gbc.gridy = 4;
        JLabel amount_label = new JLabel("Revenue:");
        amount_label.setOpaque(false);
        amount_label.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(amount_label, gbc);

        gbc.gridy = 5;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        CustomComponents.CustomButton cancel = new CustomComponents.CustomButton("Cancel",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(56, 53, 70), new Color(73, 69, 87),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        panel.add(cancel, gbc);

        gbc.gridx = 1;
        JPanel button_panel = new JPanel(new GridBagLayout());
        button_panel.setOpaque(false);
        panel.add(button_panel, gbc);

        gbc.gridx = 0;
        JLabel placeholder = new JLabel("");
        placeholder.setOpaque(false);
        button_panel.add(placeholder, gbc);

        gbc.gridx = 1;
        CustomComponents.CustomButton confirm = new CustomComponents.CustomButton("Confirm",
                merriweather.deriveFont(Font.PLAIN), new Color(255, 255, 255), new Color(255, 255, 255),
                new Color(209, 88, 128), new Color(237, 136, 172),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        button_panel.add(confirm, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 5;
        gbc.weighty =1;
        gbc.fill = GridBagConstraints.BOTH;
        JPanel inner1 = new JPanel(new GridBagLayout());
        inner1.setOpaque(true);
        inner1.setBackground(Color.WHITE);
        inner1.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
        panel.add(inner1, gbc);

        gbc.gridy = 2;
        JPanel inner2 = new JPanel(new GridBagLayout());
        inner2.setOpaque(true);
        inner2.setBackground(Color.WHITE);
        inner2.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
        panel.add(inner2, gbc);

        gbc.gridy = 3;
        JLabel unitPrice =  new JLabel("RM 0");
        unitPrice.setOpaque(true);
        unitPrice.setBackground(Color.WHITE);
        unitPrice.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
        unitPrice.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(unitPrice, gbc);

        gbc.gridy = 4;
        JLabel amount = new JLabel("RM 0");
        amount.setOpaque(true);
        amount.setBackground(Color.WHITE);
        amount.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
        amount.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size)));
        panel.add(amount, gbc);

        GridBagConstraints igbc = new GridBagConstraints();
        igbc.fill = GridBagConstraints.BOTH;
        igbc.gridx = 0;
        igbc.gridy = 0;
        igbc.weightx = 5;
        igbc.weighty = 0;
        igbc.insets = new Insets(5, 10, 10, 10);
        itemname = new CustomComponents.EmptyTextField(20, "",
                Color.BLACK);
        itemname.setPreferredSize(new Dimension(200, 25));
        itemname.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
        itemname.addActionListener(_ -> {SwingUtilities.invokeLater(quantity::requestFocusInWindow);});
        itemname.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                itemname.setForeground(Color.BLACK);
                itemname.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
                itemname.setToolTipText("Enter the item name.");
            }

            @Override
            public void focusLost(FocusEvent e) {
                itemname.setToolTipText("");
                String input = itemname.getText().trim();
                if (!input.isEmpty()) {
                    List<Item> itemList = new Item().ListAll();
                    boolean itemExists = false;

                    for (Item item : itemList) {
                        if (item.getItemName().equalsIgnoreCase(input)) {
                            itemExists = true;
                            break;
                        }
                    }

                    if (!itemExists) {
                        itemname.setForeground(new Color(159, 4, 4));
                        Font font = itemname.getFont();
                        Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                        itemname.setFont(font.deriveFont(attributes));
                        itemname.setToolTipText("Item name does not exist.");
                    }
                }
            }
        });
        inner1.add(itemname, igbc);


        quantity = new CustomComponents.EmptyTextField(20, "",
                Color.BLACK);
        quantity.setPreferredSize(new Dimension(200, 25));
        quantity.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
        quantity.addActionListener(_ -> {SwingUtilities.invokeLater(amount::requestFocusInWindow);});
        quantity.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                quantity.setForeground(Color.BLACK);
                quantity.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
                quantity.setToolTipText("Enter sold quantity of the item.");
            }

            @Override
            public void focusLost(FocusEvent e) {
                quantity.setToolTipText("");
                String input = quantity.getText().trim();
                try {
                    int value = Integer.parseInt(input);
                    if (value < 0) {
                        quantity.setForeground(new Color(159, 4, 4));
                        Font font = quantity.getFont();
                        Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                        quantity.setFont(font.deriveFont(attributes));
                        quantity.setToolTipText("Sold Quantity must be a non-negative integer.");
                        return;
                    }

                    String itemName = itemname.getText().trim();
                    Item tempItem = new Item().GetObjectByName(itemName);
                    if (tempItem != null && value >  tempItem.getStockCount()) {
                        quantity.setForeground(new Color(159, 4, 4));
                        Font font = quantity.getFont();
                        Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                        quantity.setFont(font.deriveFont(attributes));
                        quantity.setToolTipText("Quantity exceeds available stock (" + tempItem.getStockCount() + ").");
                    }

                } catch (NumberFormatException ex) {
                    quantity.setForeground(new Color(159, 4, 4));
                    Font font = quantity.getFont();
                    Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                    attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                    quantity.setFont(font.deriveFont(attributes));
                    quantity.setToolTipText("Sold quantity must be an integer.");
                }
            }
        });
        ((AbstractDocument) quantity.getDocument()).setDocumentFilter(new DigitLimitFilter(9));
        inner2.add(quantity, igbc);

        Runnable updatePrice = () -> {
            if (itemname.getText().isEmpty()|| new Item().NameChecker(itemname.getText().strip())){
                unitPrice.setText("Item not found!");
            } else {
                double UnitPrice = new Item().GetObjectByName(itemname.getText().strip()).getUnitPrice();
                unitPrice.setText(" RM " + String.format("%.2f", UnitPrice));
            }
        };

        Runnable updateTotal = () -> {
            if (Objects.equals(unitPrice.getText(), "Item not found!")){
                amount.setText("Item not found!");
            } else {
                double UnitPrice = new Item().GetObjectByName(itemname.getText().strip()).getUnitPrice();

                amount.setText(" RM " + String.format("%.2f", UnitPrice * Double.parseDouble(quantity.getText())));
            }
        };

        DocumentListener listener1 = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                updatePrice.run();
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }

            public void removeUpdate(DocumentEvent e) {
                updatePrice.run();
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }

            public void changedUpdate(DocumentEvent e) {
                updatePrice.run();
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }
        };

        DocumentListener listener2 = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }

            public void removeUpdate(DocumentEvent e) {
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }

            public void changedUpdate(DocumentEvent e) {
                if (!quantity.getText().isEmpty()) {
                    updateTotal.run();
                }
            }
        };
        itemname.getDocument().addDocumentListener(listener1);
        quantity.getDocument().addDocumentListener(listener2);

        CustomComponents.CustomXIcon icon_clear1 = new CustomComponents.CustomXIcon((int) (base_size * 0.8), 3,
                new Color(209, 209, 209), true);
        CustomComponents.CustomXIcon icon_clear2 = new CustomComponents.CustomXIcon((int) (base_size * 0.8), 3,
                Color.BLACK, true);

        igbc.gridx = 3;
        igbc.weightx = 1;
        JButton clear1 = new JButton(icon_clear1);
        clear1.setRolloverIcon(icon_clear2);
        clear1.setOpaque(false);
        clear1.setFocusable(false);
        clear1.setBorder(BorderFactory.createEmptyBorder());
        clear1.addActionListener(_ -> {itemname.Reset();});
        inner1.add(clear1, igbc);

        JButton clear2 = new JButton(icon_clear1);
        clear2.setRolloverIcon(icon_clear2);
        clear2.setOpaque(false);
        clear2.setFocusable(false);
        clear2.setBorder(BorderFactory.createEmptyBorder());
        clear2.addActionListener(_ -> {quantity.Reset();});
        inner2.add(clear2, igbc);

        cancel.addActionListener(_ -> {
            dialog.dispose();
        });

        confirm.addActionListener(_ -> {
            if (itemname.getText().isEmpty() || quantity.getText().isEmpty() || amount.getText().isEmpty()) {
                CustomComponents.CustomOptionPane.showErrorDialog(
                        parent,
                        "Fields cannot be left empty or just contain spaces!",
                        "Error",
                        new Color(209, 88, 128),
                        new Color(255, 255, 255),
                        new Color(237, 136, 172),
                        new Color(255, 255, 255)
                );
            } else {
                if (new Item().NameChecker(itemname.getText().trim())) {
                    CustomComponents.CustomOptionPane.showErrorDialog(
                            parent,
                            "Item name doesn't exist or is empty!",
                            "Error",
                            new Color(209, 88, 128),
                            new Color(255, 255, 255),
                            new Color(237, 136, 172),
                            new Color(255, 255, 255)
                    );
                } else if (Double.parseDouble(quantity.getText()) == 0 ||
                        Double.parseDouble(quantity.getText()) > new Item().GetObjectByName(itemname.getText().strip()).getStockCount()) {
                    CustomComponents.CustomOptionPane.showErrorDialog(
                            parent,
                            "Invalid quantity!",
                            "Error",
                            new Color(209, 88, 128),
                            new Color(255, 255, 255),
                            new Color(237, 136, 172),
                            new Color(255, 255, 255)
                    );
                } else {
                    String itemName = itemname.getText().trim();
                    int quantitySold = Integer.parseInt(quantity.getText().trim());
                    double UnitPrice = new Item().GetObjectByName(itemname.getText().strip()).getUnitPrice();
                    double revenue = UnitPrice * Double.parseDouble(quantity.getText());
                    LocalDate currentDate = LocalDate.now();
                    List<Sales> allSales = new Sales().ListAll();
                    String sales_id = "";
                    boolean repeated = false;
                    for (Sales sls : allSales) {
                        if (sls.getSalesDate().toString().equals(currentDate.toString()) && Objects.equals(sls.getSalesMgrID(), current_user.getUserID())) {
                            sales_id = sls.getSalesID();
                            repeated = true;
                            break;
                        }
                    }
                    if (!repeated) {
                        sales_id = new Sales().IdMaker();
                        Sales newSales = new Sales(sales_id, currentDate, current_user.getUserID());
                        new Sales().AddNew(newSales);
                    }

                    String itemID = new Item().GetObjectByName(itemName).getItemID();
                    Item item = new Item().GetObjectByID(itemID);
                    List<Item_Sales> allItemSales = new Item_Sales().ListAll();
                    repeated = false;
                    for (Item_Sales it_sls : allItemSales) {
                        if (Objects.equals(it_sls.getSalesID(), sales_id) && Objects.equals(it_sls.getItemID(), itemID)) {
                            repeated = true;
                            break;
                        }
                    }
                    if (repeated) {
                        Item_Sales itemSales = new Item_Sales().GetWithBoth(itemID, sales_id);
                        itemSales.setQuantity(itemSales.getQuantity() + quantitySold);
                        new Item_Sales().ModifyByBoth(itemID, sales_id, itemSales);
                    } else {
                        Item_Sales newItemSales = new Item_Sales(itemID, sales_id, quantitySold, revenue);
                        new Item_Sales().AddNew(newItemSales);
                    }
                    item.setStockCount(item.getStockCount() - quantitySold);
                    new Item().Modify(itemID, item);

                    CustomComponents.CustomOptionPane.showInfoDialog(
                            parent,
                            "Sales Entry Added Successfully!",
                            "Success",
                            new Color(209, 88, 128),
                            new Color(255, 255, 255),
                            new Color(237, 136, 172),
                            new Color(255, 255, 255)
                    );

                    dialog.dispose();
                }
            }
        });


        dialog.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Component clickedComponent = e.getComponent();
                SwingUtilities.invokeLater(clickedComponent::requestFocusInWindow);
            }
        });
        dialog.setContentPane(panel);
        dialog.setVisible(true);
        SwingUtilities.invokeLater(title::requestFocusInWindow);
    }

    static class DigitLimitFilter extends DocumentFilter {
        private final int maxLength;

        public DigitLimitFilter(int maxLength) {
            this.maxLength = maxLength;
        }

        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                throws BadLocationException {
            if (string != null && string.matches("\\d+")) {
                int newLength = fb.getDocument().getLength() + string.length();
                if (newLength <= maxLength) {
                    super.insertString(fb, offset, string, attr);
                } else {
                    int allowed = maxLength - fb.getDocument().getLength();
                    if (allowed > 0) {
                        super.insertString(fb, offset, string.substring(0, allowed), attr);
                    }
                }
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            if (text != null && text.matches("\\d+")) {
                int currentLength = fb.getDocument().getLength();
                int newLength = currentLength - length + text.length();
                if (newLength <= maxLength) {
                    super.replace(fb, offset, length, text, attrs);
                } else {
                    int allowed = maxLength - (currentLength - length);
                    if (allowed > 0) {
                        super.replace(fb, offset, length, text.substring(0, allowed), attrs);
                    }
                }
            } else if (Objects.requireNonNull(text).isEmpty()) {
                super.replace(fb, offset, length, text, attrs);
            }
        }

        @Override
        public void remove(FilterBypass fb, int offset, int length)
                throws BadLocationException {
            super.remove(fb, offset, length);
        }
    }
}

