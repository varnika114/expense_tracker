import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {

    JButton addExpense, viewExpense;

    Dashboard() {

        setTitle("Expense Tracker Dashboard");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        addExpense = new JButton("Add Expense");
        addExpense.setBounds(100, 60, 180, 40);
        add(addExpense);

        viewExpense = new JButton("View Expenses");
        viewExpense.setBounds(100, 140, 180, 40);
        add(viewExpense);

        addExpense.addActionListener(this);
        viewExpense.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addExpense) {
            new AddExpenseFrame();
        }

        if (e.getSource() == viewExpense) {
            new ViewExpenseFrame();
        }
    }
}