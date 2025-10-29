package SalesMgr;

import Admin.*;
import Classes.*;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.font.TextAttribute;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class AddPurchaseRequisition {
    private static JFrame parent;
    private static Font merriweather, boldonse;
    private static JPanel content;
    private static User current_user;
    private static String itemNames;
    private static JComboBox<Object> itemComboBox, supplierComboBox;
    private static CustomComponents.EmptyTextField quantity;
    private static JLabel price, total;
    private static JDialog dialog;

    public static void Loader(JFrame parent, Font merriweather, Font boldonse, JPanel content, User current_user) {
        AddPurchaseRequisition.parent = parent;
        AddPurchaseRequisition.merriweather = merriweather;
        AddPurchaseRequisition.boldonse = boldonse;
        AddPurchaseRequisition.content = content;
        AddPurchaseRequisition.current_user = current_user;
    }

    public static void ShowPage(){
        JDialog dialog = new JDialog(parent, "Add Purchase Requisition", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(650, 350);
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
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 10, 10, 0);
        JLabel title = new JLabel("Create Purchase Requisition");
        title.setOpaque(false);
        title.setFont(merriweather.deriveFont(Font.BOLD, (float) (base_size * 1.3)));
        panel.add(title, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(0, 10, 10, 0);
        JLabel label1 = new JLabel("ItemName:");
        label1.setOpaque(false);
        label1.setFont(merriweather.deriveFont(Font.PLAIN, (float)(base_size)));
        panel.add(label1, gbc);

        gbc.gridy = 2;
        JLabel label2 = new JLabel("Supplier:");
        label2.setOpaque(false);
        label2.setFont(merriweather.deriveFont(Font.PLAIN, (float)(base_size)));
        panel.add(label2, gbc);

        gbc.gridy = 3;
        JLabel label3 = new JLabel("Quantity:");
        label3.setOpaque(false);
        label3.setFont(merriweather.deriveFont(Font.PLAIN, (float)(base_size)));
        panel.add(label3, gbc);

        gbc.gridy = 4;
        JLabel label4 = new JLabel();
        panel.add(label4, gbc);

        gbc.gridy = 5;
        JLabel label5 = new JLabel();
        panel.add(label5, gbc);

        gbc.gridy = 6;
        JLabel type_label6 = new JLabel();
        panel.add(type_label6, gbc);

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 10);
        JPanel button_panel1 = new JPanel(new GridBagLayout());
        button_panel1.setOpaque(false);
        panel.add(button_panel1, gbc);

        gbc.gridx = 0;
        gbc.insets = new Insets(0, 10, 0, 0);
        CustomComponents.CustomButton cancel = new CustomComponents.CustomButton("Cancel",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(56, 53, 70), new Color(73, 69, 87),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        button_panel1.add(cancel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        JLabel blank1 = new JLabel();
        blank1.setOpaque(false);
        button_panel1.add(blank1, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(0, 0, 10, 10);
        JPanel button_panel2 = new JPanel(new GridBagLayout());
        button_panel2.setOpaque(false);
        panel.add(button_panel2, gbc);

        gbc.gridx = 0;
        gbc.insets = new Insets(0, 0, 0, 0);
        JLabel blank2 = new JLabel();
        blank2.setOpaque(false);
        button_panel2.add(blank2, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        CustomComponents.CustomButton confirm = new CustomComponents.CustomButton("Confirm",
                merriweather.deriveFont(Font.PLAIN), Color.WHITE, Color.WHITE,
                new Color(209, 88, 128), new Color(237, 136, 172),
                Main.transparent, 0, base_size, Main.transparent, false, 5, false,
                null, 0, 0, 0);
        button_panel2.add(confirm, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        List<String> itemComboBoxData = new ArrayList<>();
        List<Item> itemsForPO = new Item().ListAll();
        for (Item item : itemsForPO){
            itemComboBoxData.add(item.getItemName());
        }
        itemComboBox = new JComboBox<>(itemComboBoxData.toArray());
        itemComboBox.setFocusable(false);
        itemComboBox.setFont(merriweather.deriveFont(Font.PLAIN));
        itemComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(() -> {
                    String selectedItemName = Objects.requireNonNull(itemComboBox.getSelectedItem()).toString();
                    Item selectedItem = new Item().GetObjectByName(selectedItemName);
                    if (selectedItem == null) return;

                    String selectedItemID = selectedItem.getItemID();

                    List<Item_Supplier> links = new Item_Supplier().ListAllWithFilter(selectedItemID);
                    if (!links.isEmpty()) {
                        Item_Supplier itemSupplierLink = links.getFirst();
                        String supplierID = itemSupplierLink.getSupplierID();

                        Item_Supplier match = new Item_Supplier().GetWithBoth(selectedItemID, supplierID);
                        if (match != null) {
                            Supplier supplier = new Supplier().GetObjectByID(match.getSupplierID());
                            supplierComboBox.removeAllItems();
                            if (supplier != null) {
                                supplierComboBox.addItem(supplier.getSupplierName());
                            }
                            supplierComboBox.repaint();
                            supplierComboBox.revalidate();
                        }
                    }
                });
            }
        });
        itemComboBox.setSelectedIndex(0);
        itemComboBox.getActionListeners()[0].actionPerformed(new ActionEvent(itemComboBox, ActionEvent.ACTION_PERFORMED, ""));
        panel.add(itemComboBox, gbc);

        supplierComboBox = new JComboBox<>();
        supplierComboBox.setFocusable(false);
        supplierComboBox.setFont(merriweather.deriveFont(Font.PLAIN));
        gbc.gridy = 2;
        panel.add(supplierComboBox, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(3, 2, 3, 2);
        JPanel inner1 = new JPanel(new GridBagLayout());
        inner1.setOpaque(true);
        inner1.setBackground(Color.WHITE);
        inner1.setBorder(BorderFactory.createLineBorder(new Color(209, 209, 209), 1));
        panel.add(inner1, gbc);

        gbc.gridx = 0;
        gbc.gridy = 0;
        quantity = new CustomComponents.EmptyTextField(20, "", new Color(0, 0, 0));
        quantity.setPreferredSize(new Dimension(200, 25));
        quantity.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
        quantity.addActionListener(_ -> SwingUtilities.invokeLater(confirm::doClick));
        quantity.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                quantity.setForeground(Color.BLACK);
                quantity.setFont(merriweather.deriveFont(Font.PLAIN, (float) (base_size * 0.8)));
                quantity.setToolTipText("Enter quantity.");
            }

            @Override
            public void focusLost(FocusEvent e) {
                quantity.setToolTipText("");
                String input = quantity.getText().trim();
                try {
                    int value = Integer.parseInt(input);
                    if (value <= 0) {
                        quantity.setForeground(new Color(159, 4, 4));
                        Font font = quantity.getFont();
                        Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                        quantity.setFont(font.deriveFont(attributes));
                        quantity.setToolTipText("Quantity must be a positive integer.");
                    }
                } catch (NumberFormatException ex) {
                    quantity.setForeground(new Color(159, 4, 4));
                    Font font = quantity.getFont();
                    Map<TextAttribute, Object> attributes = new java.util.HashMap<>(font.getAttributes());
                    attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                    quantity.setFont(font.deriveFont(attributes));
                    quantity.setToolTipText("Quantity must be a valid integer.");
                }
            }
        });
        ((AbstractDocument) quantity.getDocument()).setDocumentFilter(new DigitLimitFilter(9));
        inner1.add(quantity, gbc);

        cancel.addActionListener(_ -> {
            dialog.dispose();
        });

        confirm.addActionListener(_ -> {
            String itemName = Objects.requireNonNull(itemComboBox.getSelectedItem()).toString();
            String supplierName = Objects.requireNonNull(supplierComboBox.getSelectedItem()).toString();
            String qtyText = quantity.getText().trim();

            if (itemName.isEmpty() || supplierName.isEmpty() || qtyText.isEmpty()) {
                CustomComponents.CustomOptionPane.showErrorDialog(
                        parent,
                        "Fields cannot be left empty!",
                        "Input Error",
                        new Color(209, 88, 128),
                        Color.WHITE,
                        new Color(237, 136, 172),
                        Color.WHITE
                );
            } else if (!qtyText.matches("\\d+")) {
                CustomComponents.CustomOptionPane.showErrorDialog(
                        parent,
                        "Quantity must be a valid whole number!",
                        "Format Error",
                        new Color(209, 88, 128),
                        Color.WHITE,
                        new Color(237, 136, 172),
                        Color.WHITE
                );
            } else {
                int qty = Integer.parseInt(qtyText);
                if (qty <= 0) {
                    CustomComponents.CustomOptionPane.showErrorDialog(
                            parent,
                            "Quantity must be a positive number!",
                            "Quantity Error",
                            new Color(209, 88, 128),
                            Color.WHITE,
                            new Color(237, 136, 172),
                            Color.WHITE
                    );
                } else {
                    Item item = new Item().GetObjectByName(itemName);
                    if (item == null) {
                        CustomComponents.CustomOptionPane.showErrorDialog(
                                parent,
                                "Selected item \"" + itemName + "\" does not exist!",
                                "Item Error",
                                new Color(209, 88, 128),
                                Color.WHITE,
                                new Color(237, 136, 172),
                                Color.WHITE
                        );
                    } else {
                        Supplier supplier = new Supplier().GetObjectByName(supplierName);
                        if (supplier == null) {
                            CustomComponents.CustomOptionPane.showErrorDialog(
                                    parent,
                                    "Selected supplier \"" + supplierName + "\" does not exist!",
                                    "Supplier Error",
                                    new Color(209, 88, 128),
                                    Color.WHITE,
                                    new Color(237, 136, 172),
                                    Color.WHITE
                            );
                        } else {
                            String itemID = item.getItemID();
                            String supplierID = supplier.getSupplierID();
                            String prID = new PurchaseRequisition().IdMaker();
                            LocalDate currentDate = LocalDate.now();

                            PurchaseRequisition pr = new PurchaseRequisition(
                                    prID, itemID, supplierID, qty, currentDate, current_user.getUserID(), 0
                            );

                            new PurchaseRequisition().AddNew(pr);

                            CustomComponents.CustomOptionPane.showInfoDialog(
                                    parent,
                                    "Purchase Requisition Added Successfully!",
                                    "Success",
                                    new Color(209, 88, 128),
                                    Color.WHITE,
                                    new Color(237, 136, 172),
                                    Color.WHITE
                            );

                            dialog.dispose();
                        }
                    }
                }
            }
        });

        dialog.setContentPane(panel);
        dialog.setVisible(true);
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
