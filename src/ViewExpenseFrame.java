import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ViewExpenseFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    ViewExpenseFrame() {

        setTitle("View Expenses");
        setSize(700, 400);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Title");
        model.addColumn("Amount");
        model.addColumn("Category");
        model.addColumn("Date");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        add(sp);

        loadExpenses();

        setVisible(true);
    }

    void loadExpenses() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM expenses");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getDate("expense_date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}