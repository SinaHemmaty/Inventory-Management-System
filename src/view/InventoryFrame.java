package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import java.awt.*;


public class InventoryFrame extends JFrame {

    private JTable table;

    private JLabel searchLabel;

    private JTextField idField;
    private JTextField nameField;
    private JTextField priceField;
    private JTextField qtyField;
    private JTextField searchField;

    private RoundedButton addBtn;
    private RoundedButton removeBtn;
    private RoundedButton updateBtn;
    private RoundedButton clearBtn;

    private DefaultTableModel Model;

    public DefaultTableModel getModel(){
        return Model;
    }

    public InventoryFrame() {

        setTitle("Inventory");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"ID", "Name", "Price", "Qty"};

        Model = new DefaultTableModel(columns, 0);




       DefaultTableCellRenderer center = new DefaultTableCellRenderer();
       center.setHorizontalAlignment(JLabel.CENTER);

       table = new JTable(Model){

           @Override

           public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
               Component c = super.prepareRenderer(renderer, row, column);

               if (!isRowSelected(row)) {
                   if (row % 2 == 0) {
                       c.setBackground(new Color(230, 240, 255));
                   } else {
                       c.setBackground(new Color(255, 255, 255));
                   }
               }
               return c;
           }
       };


        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);
        table.getColumnModel().getColumn(3).setCellRenderer(center);

        table.setRowHeight(32);


        Font font = new Font("Segoe UI", Font.PLAIN, 14);
        table.setFont(font);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));


        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(45, 45, 45));
        header.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mousePressed(java.awt.event.MouseEvent e){
                table.clearSelection();
                idField.setText("");
                nameField.setText("");
                priceField.setText("");
                qtyField.setText("");
                idField.setEditable(true);
            }
        });

        add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        idField = new JTextField(5);
        nameField = new JTextField(15);
        priceField = new JTextField(5);
        qtyField = new JTextField(5);
        searchField = new JTextField(70);

        searchLabel = new JLabel("🔍");

        addBtn = new RoundedButton("Add");
        removeBtn = new RoundedButton("Remove");
        updateBtn = new RoundedButton("Update");
        clearBtn = new RoundedButton("Clear");


        addBtn.setBackground(new Color(76, 175, 80));
        updateBtn.setBackground(new Color(33, 150, 243));
        removeBtn.setBackground(new Color(244, 67, 54));
        clearBtn.setBackground(new Color(255, 193, 7));

        addBtn.setForeground(Color.WHITE);
        removeBtn.setForeground(Color.WHITE);
        updateBtn.setForeground(Color.WHITE);
        clearBtn.setForeground(Color.WHITE);

        addBtn.setBorderColor(new Color(76, 175, 80));
        updateBtn.setBorderColor(new Color(33, 150, 243));
        removeBtn.setBorderColor((new Color(244, 67, 54)));
        clearBtn.setBorderColor(new Color(255, 193, 7));

        getRootPane().setDefaultButton(addBtn);

        panel.add(new JLabel("Id"));
        panel.add(idField);

        panel.add(new JLabel("Name"));
        panel.add(nameField);

        panel.add(new JLabel("Price"));
        panel.add(priceField);

        panel.add(new JLabel("Qty"));
        panel.add(qtyField);

        panel2.add(searchField);

        panel2.add(searchLabel);

        panel.add(addBtn);
        panel.add(removeBtn);
        panel.add(updateBtn);
        panel.add(clearBtn);

        add(panel, BorderLayout.SOUTH);
        add(panel2, BorderLayout.NORTH);

        table.setShowGrid(false);

        table.setSelectionBackground(new Color(208, 231, 255));
        table.getTableHeader().setBackground(Color.gray);

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                idField.setText(table.getValueAt(row, 0).toString());
                nameField.setText(table.getValueAt(row, 1).toString());
                priceField.setText(table.getValueAt(row, 2).toString());
                qtyField.setText(table.getValueAt(row, 3).toString());

                idField.setEditable(false);

            }

        });

    }




    public JTable getTable(){
        return table;
    }

    public JTextField getIdField(){
        return idField;
    }

    public JButton getAddBtn(){
        return addBtn;
    }

    public JTextField getNameField(){
        return nameField;
    }

    public JTextField getPriceField(){
        return priceField;
    }

    public JTextField getQtyField(){
        return qtyField;
    }

    public JButton getRemoveBtn(){
        return removeBtn;
    }

    public JButton getUpdateBtn(){
        return updateBtn;
    }

    public JButton getClearBtn(){
        return clearBtn;
    }

    public JTextField getSearchField(){
        return searchField;
    }

}

class RoundedButton extends JButton{

    private int radius = 25;

   private Color borderColor = Color.BLACK;

   public void setBorderColor(Color color){
       this.borderColor = color;
   }


    public RoundedButton(String text){
        super(text);
        setContentAreaFilled(false);
    }


   @Override
    protected void paintComponent(Graphics g){

       Graphics2D g2 = (Graphics2D) g.create();
       g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(),  radius, radius);

       super.paintComponent(g2);
       g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g){
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, radius, radius);
        g2.dispose();
    }
}
