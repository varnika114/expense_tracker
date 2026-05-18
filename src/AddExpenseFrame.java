import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class AddExpenseFrame extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField tf1, tf2, tf3, tf4;
    JButton addBtn;

    AddExpenseFrame() {

        setTitle("Add Expense");
        setSize(400, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        l1 = new JLabel("Title");
        l1.setBounds(50, 50, 100, 30);
        add(l1);

        tf1 = new JTextField();
        tf1.setBounds(150, 50, 150, 30);
        add(tf1);

        l2 = new JLabel("Amount");
        l2.setBounds(50, 100, 100, 30);
        add(l2);

        tf2 = new JTextField();
        tf2.setBounds(150, 100, 150, 30);
        add(tf2);

        l3 = new JLabel("Category");
        l3.setBounds(50, 150, 100, 30);
        add(l3);

        tf3 = new JTextField();
        tf3.setBounds(150, 150, 150, 30);
        add(tf3);

        l4 = new JLabel("Date (YYYY-MM-DD)");
        l4.setBounds(20, 200, 150, 30);
        add(l4);

        tf4 = new JTextField();
        tf4.setBounds(170, 200, 130, 30);
        add(tf4);

        addBtn = new JButton("Add Expense");
        addBtn.setBounds(120, 280, 140, 40);
        add(addBtn);

        addBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String title = tf1.getText();
        double amount = Double.parseDouble(tf2.getText());
        String category = tf3.getText();
        String date = tf4.getText();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO expenses(title,amount,category,expense_date) VALUES(?,?,?,?)"
            );

            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, date);

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Expense Added Successfully");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
