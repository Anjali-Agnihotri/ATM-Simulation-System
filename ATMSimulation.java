import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class ATMSimulation extends JFrame implements ActionListener {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTextField pinField;
    private JLabel balanceLabel;

    private double balance = 1000.0; 
    private final String PIN = "1234";

    public ATMSimulation() {
        setTitle("ATM Simulation System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

       
        mainPanel.add(createLoginPanel(), "Login");
        mainPanel.add(createMenuPanel(), "Menu");

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1));

        JLabel label = new JLabel("Enter PIN:", JLabel.CENTER);
        pinField = new JTextField();
        JButton loginBtn = new JButton("Login");

        loginBtn.addActionListener(e -> {
            if (pinField.getText().equals(PIN)) {
                cardLayout.show(mainPanel, "Menu");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid PIN");
            }
        });

        panel.add(label);
        panel.add(pinField);
        panel.add(loginBtn);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 1));

        balanceLabel = new JLabel("Balance: ₹" + balance, JLabel.CENTER);

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton checkBtn = new JButton("Check Balance");
        JButton exitBtn = new JButton("Exit");

        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        checkBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        panel.add(balanceLabel);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(checkBtn);
        panel.add(exitBtn);

        return panel;
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Deposit")) {
            String input = JOptionPane.showInputDialog("Enter amount to deposit:");
            double amount = Double.parseDouble(input);
            balance += amount;
            updateBalance();
        }

        if (command.equals("Withdraw")) {
            String input = JOptionPane.showInputDialog("Enter amount to withdraw:");
            double amount = Double.parseDouble(input);

            if (amount > balance) {
                JOptionPane.showMessageDialog(this, "Insufficient Balance");
            } else {
                balance -= amount;
                updateBalance();
            }
        }

        if (command.equals("Check Balance")) {
            JOptionPane.showMessageDialog(this, "Current Balance: ₹" + balance);
        }

        if (command.equals("Exit")) {
            System.exit(0);
        }
    }

    private void updateBalance() {
        balanceLabel.setText("Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        new ATMSimulation();
    }
}
