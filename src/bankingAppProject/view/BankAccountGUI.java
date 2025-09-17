package bankingAppProject.view;





import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import bankingAppProject.enums.TransactionType;
import bankingAppProject.model.AccountOwner;
import bankingAppProject.model.Bank;
import bankingAppProject.model.BankAccount;

public class BankAccountGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private JComboBox<TransactionType> transactionTypeSelector;
    private JTextField amountTextField;
    private JLabel balanceLabel;
    private JLabel ownerLabel;
    private BankAccount bankAccount;

    public BankAccountGUI() {
        bankAccount = new BankAccount(
            "ACC001",
            new AccountOwner("Max", "Mustermann"),
            new Bank("Deutsche Bank", "Alexanderplatz 5, 10178 Berlin"),
            1000.0
        );

        initialise();
    }

    private void initialise() {
        setTitle("Bank Account Manager");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(new Color(250, 252, 255));
        content.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

       
        JLabel header = new JLabel("💼 Bank Account Dashboard", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.setForeground(new Color(40, 60, 90));
        content.add(header, BorderLayout.NORTH);

        
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(250, 252, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.anchor = GridBagConstraints.WEST;

       
        ownerLabel = new JLabel("👤 Owner: " +
            bankAccount.getAccountOwner().getFirstName() + " " +
            bankAccount.getAccountOwner().getLastName());
        ownerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        centerPanel.add(ownerLabel, gbc);

        
        balanceLabel = new JLabel("💰 Balance: €" + bankAccount.getBalance());
        balanceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        gbc.gridy = 1;
        centerPanel.add(balanceLabel, gbc);

       
        JLabel transactionLabel = new JLabel("Transaction Type:");
        transactionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        centerPanel.add(transactionLabel, gbc);

        transactionTypeSelector = createTransactionTypeSelector();
        transactionTypeSelector.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        centerPanel.add(transactionTypeSelector, gbc);

       
        JLabel amountLabel = new JLabel("Amount (€):");
        amountLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0;
        gbc.gridy = 3;
        centerPanel.add(amountLabel, gbc);

        amountTextField = new JTextField(10);
        amountTextField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 1;
        centerPanel.add(amountTextField, gbc);

     
        JButton processButton = createProcessTransactionButton();
        processButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        processButton.setBackground(new Color(0, 120, 215));
        processButton.setForeground(Color.WHITE);
        processButton.setFocusPainted(false);
        processButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        centerPanel.add(processButton, gbc);

        content.add(centerPanel, BorderLayout.CENTER);
        add(content);
        setVisible(true);
    }

    private JComboBox<TransactionType> createTransactionTypeSelector() {
        JComboBox<TransactionType> comboBox = new JComboBox<>();
        for (TransactionType type : TransactionType.values()) {
            comboBox.addItem(type);
        }
        return comboBox;
    }

    private JButton createProcessTransactionButton() {
        JButton button = new JButton("Process Transaction");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TransactionType selectedType = (TransactionType) transactionTypeSelector.getSelectedItem();
                String input = amountTextField.getText();

                if (!isValidAmount(input)) {
                    JOptionPane.showMessageDialog(null, " Invalid amount. Please enter a valid number.");
                    return;
                }

                double amount = Double.parseDouble(input);

                if (selectedType == TransactionType.DEPOSIT) {
                    if (amount >= 0) {
                        bankAccount.deposit(amount);
                        JOptionPane.showMessageDialog(null, " Deposit successful.");
                    } else {
                        JOptionPane.showMessageDialog(null, " Amount must be non-negative.");
                    }
                } else if (selectedType == TransactionType.WITHDRAW) {
                    if (amount > 0 && amount <= bankAccount.getBalance()) {
                        bankAccount.withdraw(amount);
                        JOptionPane.showMessageDialog(null, " Withdrawal successful.");
                    } else {
                        JOptionPane.showMessageDialog(null, " You've exceeded your balance or entered an invalid amount.");
                    }
                }

                balanceLabel.setText(" Balance: €" + bankAccount.getBalance());
                amountTextField.setText("");
            }
        });
        return button;
    }

    private boolean isValidAmount(String text) {
        if (text == null || text.trim().isEmpty()) return false;
        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}