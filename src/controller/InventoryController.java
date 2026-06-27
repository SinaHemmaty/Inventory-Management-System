package controller;

import model.Inventory;
import model.Product;
import view.InventoryFrame;
import javax.swing.*;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;

import static com.sun.xml.internal.fastinfoset.alphabet.BuiltInRestrictedAlphabets.table;

public class InventoryController {

    private TableRowSorter sorter;

    private Inventory inventory;
    private InventoryFrame view;


    public InventoryController(Inventory inventory, InventoryFrame view) {

        sorter = new TableRowSorter(view.getModel());
        view.getTable().setRowSorter(sorter);


        this.inventory = inventory;
        this.view = view;

        view.getAddBtn().addActionListener(e -> addProduct());
        view.getRemoveBtn().addActionListener(e -> removeProduct());
        view.getUpdateBtn().addActionListener(e -> updateStock());
        view.getClearBtn().addActionListener(e -> clear());

        view.getSearchField().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                search();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                search();

            }
        });
    }

    private void addProduct() {

        try {


            if (view.getIdField().getText().trim().isEmpty() ||
                    view.getNameField().getText().trim().isEmpty() ||
                    view.getPriceField().getText().trim().isEmpty() ||
                    view.getQtyField().getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "One or More fields are empty.");
                return;
            }

            int id = Integer.parseInt(view.getIdField().getText());
            String name = view.getNameField().getText();
            double price = Double.parseDouble(view.getPriceField().getText());
            int qty = Integer.parseInt(view.getQtyField().getText());


            if (inventory.findProductById(id) != null) {
                JOptionPane.showMessageDialog(view, "ID already exists");
                return;

            }

            Product p = new Product(id, name, price, qty);

            inventory.addProduct(p);

            view.getModel().addRow(new Object[]{id, name, price, qty});

            view.getIdField().setText("");
            view.getNameField().setText("");
            view.getPriceField().setText("");
            view.getQtyField().setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }

    }

    private void removeProduct() {

        int viewIndex = view.getTable().getSelectedRow();

        if (viewIndex != -1) {

            int confirm = JOptionPane.showConfirmDialog(
                    view,
                    "Are you sure you want to remove this row ?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION) {

                int modelIndex = view.getTable().convertRowIndexToModel(viewIndex);
                view.getModel().removeRow(modelIndex);

            }

        } else {
            JOptionPane.showMessageDialog(view, "Select a row first");
        }
    }

    private void updateStock() {

        int row = view.getTable().getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a row to update.");
            return;
        }

        try {

            int id = Integer.parseInt(view.getIdField().getText());
            String name = view.getNameField().getText();
            double price = Double.parseDouble(view.getPriceField().getText());
            int qty = Integer.parseInt(view.getQtyField().getText());

            inventory.updateProduct(id, name, price, qty);

            view.getModel().setValueAt(name, row, 1);
            view.getModel().setValueAt(price, row, 2);
            view.getModel().setValueAt(qty, row, 3);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage());
        }

    }

    private void clear() {
        view.getPriceField().setText("");
        view.getQtyField().setText("");
        view.getNameField().setText("");
        view.getIdField().setText("");

        view.getIdField().setEditable(true);
    }

    private void search(){
        String text = view.getSearchField().getText();
        if(text.trim().isEmpty()){
            sorter.setRowFilter(null);
        }else{
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

}


