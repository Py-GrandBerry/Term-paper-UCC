package com.mobilemoney.system.gui;

import com.mobilemoney.system.exception.InvalidInputException;
import com.mobilemoney.system.formatter.ReceiptFormatter;
import com.mobilemoney.system.model.Customer;
import com.mobilemoney.system.model.NetworkProvider;
import com.mobilemoney.system.model.Transaction;
import com.mobilemoney.system.service.AuthService;
import com.mobilemoney.system.service.CustomerRepository;
import com.mobilemoney.system.service.TransactionService;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class MainFrame extends JFrame {
    private static final String LOGIN = "login";
    private static final String DASHBOARD = "dashboard";

    private final AuthService authService = new AuthService();
    private final CustomerRepository customerRepository = new CustomerRepository();
    private final TransactionService transactionService = new TransactionService();
    private final ReceiptFormatter receiptFormatter = new ReceiptFormatter();
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel root = new JPanel(cardLayout);

    private final DefaultTableModel customerTableModel = new DefaultTableModel(
            new String[]{"Phone", "Name", "Network", "Ghana ID", "Balance", "Status"}, 0);
    private final JTable customerTable = new JTable(customerTableModel);
    private final DefaultTableModel historyTableModel = new DefaultTableModel(
            new String[]{"Ref", "Type", "Source", "Recipient", "Amount", "Fee", "Status"}, 0);
    private final JTable historyTable = new JTable(historyTableModel);
    private final JTextArea receiptArea = new JTextArea();
    private final JTextField searchField = new JTextField(18);

    private final JTextField idField = new JTextField(10);
    private final JTextField nameField = new JTextField(16);
    private final JTextField phoneField = new JTextField(12);
    private final JTextField nationalIdField = new JTextField(12);
    private final JComboBox<NetworkProvider> networkBox = new JComboBox<>(NetworkProvider.values());
    private final JSpinner openingBalanceSpinner = new JSpinner(new SpinnerNumberModel(50.0, 0.0, 1000000.0, 10.0));

    private final JComboBox<String> transactionTypeBox = new JComboBox<>(new String[]{"Deposit", "Withdrawal", "Transfer"});
    private final JSpinner amountSpinner = new JSpinner(new SpinnerNumberModel(20.0, 0.10, 100000.0, 1.0));
    private final JTextField receiverPhoneField = new JTextField(12);
    private final JTextField noteField = new JTextField(16);

    private Customer selectedCustomer;
    private Transaction lastTransaction;

    public MainFrame() {
        super("Mobile Money Transaction System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 740));
        setSize(1180, 740);
        setLocationRelativeTo(null);

        root.add(buildLoginPanel(), LOGIN);
        root.add(buildDashboardPanel(), DASHBOARD);
        add(root);
        refreshCustomers(customerRepository.getCustomers());
        cardLayout.show(root, LOGIN);
    }

    private JPanel buildLoginPanel() {
        JPanel page = page();
        JPanel holder = new JPanel(new GridBagLayout());
        holder.setOpaque(false);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.PANEL);
        form.setPreferredSize(new Dimension(540, 470));
        form.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(202, 196, 224)),
                javax.swing.BorderFactory.createEmptyBorder(34, 42, 34, 42)));

        JTextField usernameField = new JTextField("cashier", 22);
        JTextField pinField = new JTextField("2026", 22);
        JButton loginButton = new JButton("Open Cashier Desk");
        AppTheme.accentButton(loginButton);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(0, 0, 8, 0);
        form.add(AppTheme.title("Mobile Money Transaction System"), c);

        JLabel subtitle = new JLabel("Sign in to manage customer wallets and transactions");
        subtitle.setFont(AppTheme.BODY);
        subtitle.setForeground(AppTheme.MUTED);
        c.gridy = 1;
        c.insets = new Insets(0, 0, 28, 0);
        form.add(subtitle, c);

        JLabel cashierLabel = AppTheme.section("Cashier Login");
        c.gridy = 2;
        c.insets = new Insets(0, 0, 14, 0);
        form.add(cashierLabel, c);

        addLoginField(form, 3, "Username", usernameField);
        addLoginField(form, 5, "PIN", pinField);

        c.gridy = 7;
        c.insets = new Insets(12, 0, 0, 0);
        form.add(loginButton, c);

        loginButton.addActionListener(event -> {
            try {
                authService.login(usernameField.getText(), pinField.getText());
                cardLayout.show(root, DASHBOARD);
            } catch (InvalidInputException ex) {
                error(ex.getMessage());
            }
        });

        GridBagConstraints holderC = new GridBagConstraints();
        holderC.gridx = 0;
        holderC.gridy = 0;
        holderC.insets = new Insets(0, 0, 0, 0);
        holder.add(form, holderC);
        page.add(holder, BorderLayout.CENTER);
        return page;
    }

    private JPanel buildDashboardPanel() {
        JPanel page = page();
        page.add(header(), BorderLayout.NORTH);

        customerTable.setFont(AppTheme.BODY);
        customerTable.setRowHeight(28);
        customerTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        customerTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                loadSelectedCustomer();
            }
        });

        historyTable.setFont(AppTheme.BODY);
        historyTable.setRowHeight(26);
        receiptArea.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 13));
        receiptArea.setEditable(false);

        JPanel tables = new JPanel(new BorderLayout(0, 10));
        tables.setOpaque(false);
        tables.add(searchPanel(), BorderLayout.NORTH);
        tables.add(new JScrollPane(customerTable), BorderLayout.CENTER);
        tables.add(new JScrollPane(historyTable), BorderLayout.SOUTH);
        AppTheme.pad(tables);

        ScrollablePanel right = new ScrollablePanel();
        right.setLayout(new javax.swing.BoxLayout(right, javax.swing.BoxLayout.Y_AXIS));
        right.setOpaque(false);

        JPanel customerForm = customerForm();
        JPanel transactionForm = transactionForm();
        customerForm.setAlignmentX(Component.LEFT_ALIGNMENT);
        transactionForm.setAlignmentX(Component.LEFT_ALIGNMENT);
        customerForm.setMaximumSize(new Dimension(Integer.MAX_VALUE, customerForm.getPreferredSize().height));
        transactionForm.setMaximumSize(new Dimension(Integer.MAX_VALUE, transactionForm.getPreferredSize().height));

        JScrollPane receiptPane = new JScrollPane(receiptArea);
        receiptPane.setBorder(javax.swing.BorderFactory.createTitledBorder("Transaction Receipt Preview"));
        receiptPane.setPreferredSize(new Dimension(400, 130));
        receiptPane.setAlignmentX(Component.LEFT_ALIGNMENT);

        right.add(customerForm);
        right.add(javax.swing.Box.createVerticalStrut(12));
        right.add(transactionForm);
        right.add(javax.swing.Box.createVerticalStrut(12));
        right.add(receiptPane);
        AppTheme.pad(right);

        JScrollPane rightScroll = new JScrollPane(right);
        rightScroll.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        rightScroll.getVerticalScrollBar().setUnitIncrement(16);
        rightScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        rightScroll.setPreferredSize(new Dimension(400, 10));

        page.add(tables, BorderLayout.CENTER);
        page.add(rightScroll, BorderLayout.EAST);
        return page;
    }

    private JPanel header() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 4, 24));
        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.add(AppTheme.title("Cashier Wallet Operations"), BorderLayout.NORTH);
        JLabel subtitle = new JLabel("Register wallets, process deposits, withdrawals, transfers, fees, and receipts.");
        subtitle.setFont(AppTheme.BODY);
        subtitle.setForeground(AppTheme.MUTED);
        heading.add(subtitle, BorderLayout.SOUTH);
        header.add(heading, BorderLayout.CENTER);

        JButton logoutButton = new JButton("Logout");
        AppTheme.accentButton(logoutButton);
        logoutButton.addActionListener(event -> {
            clearForm();
            receiptArea.setText("");
            lastTransaction = null;
            cardLayout.show(root, LOGIN);
        });
        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        logoutPanel.setOpaque(false);
        logoutPanel.add(logoutButton);
        header.add(logoutPanel, BorderLayout.EAST);
        return header;
    }

    private JPanel searchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setOpaque(false);
        JLabel label = new JLabel("Find Customer Wallet");
        label.setFont(AppTheme.BODY.deriveFont(java.awt.Font.BOLD));
        searchField.setFont(AppTheme.BODY);
        panel.add(label);
        panel.add(searchField);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                refreshCustomers(customerRepository.search(searchField.getText()));
            }

            public void removeUpdate(DocumentEvent e) {
                refreshCustomers(customerRepository.search(searchField.getText()));
            }

            public void changedUpdate(DocumentEvent e) {
                refreshCustomers(customerRepository.search(searchField.getText()));
            }
        });
        return panel;
    }

    private JPanel customerForm() {
        JPanel form = formPanel("Register Customer Wallet");
        row(form, 1, new JLabel("Customer ID"), idField);
        row(form, 2, new JLabel("Full Name"), nameField);
        row(form, 3, new JLabel("Phone"), phoneField);
        row(form, 4, new JLabel("Ghana ID"), nationalIdField);
        row(form, 5, new JLabel("Network"), networkBox);
        row(form, 6, new JLabel("Opening Balance"), openingBalanceSpinner);

        JButton addButton = new JButton("Create Wallet");
        JButton removeButton = new JButton("Remove Wallet");
        JButton clearButton = new JButton("Reset Form");
        AppTheme.button(addButton);
        AppTheme.accentButton(removeButton);
        AppTheme.button(clearButton);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(removeButton);
        actions.add(clearButton);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, c);

        addButton.addActionListener(event -> addCustomer());
        removeButton.addActionListener(event -> removeCustomer());
        clearButton.addActionListener(event -> clearForm());
        return form;
    }

    private JPanel transactionForm() {
        JPanel form = formPanel("Cashier Transaction Desk");
        row(form, 1, new JLabel("Transaction Type"), transactionTypeBox);
        row(form, 2, new JLabel("Amount (GHS)"), amountSpinner);
        row(form, 3, new JLabel("Receiver Phone"), receiverPhoneField);
        row(form, 4, new JLabel("Transaction Note"), noteField);

        JButton processButton = new JButton("Complete Transaction");
        JButton saveButton = new JButton("Export Receipt");
        AppTheme.button(processButton);
        AppTheme.accentButton(saveButton);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(processButton);
        actions.add(saveButton);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(actions, c);

        processButton.addActionListener(event -> processTransaction());
        saveButton.addActionListener(event -> saveReceipt());
        return form;
    }

    private JPanel formPanel(String title) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(AppTheme.PANEL);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createTitledBorder(title),
                javax.swing.BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        return panel;
    }

    private void addCustomer() {
        try {
            Customer customer = new Customer(
                    idField.getText(),
                    nameField.getText(),
                    phoneField.getText(),
                    nationalIdField.getText(),
                    (NetworkProvider) networkBox.getSelectedItem(),
                    ((Number) openingBalanceSpinner.getValue()).doubleValue());
            customerRepository.add(customer);
            selectedCustomer = customer;
            refreshCustomers(customerRepository.search(searchField.getText()));
            receiptArea.setText(receiptFormatter.walletSummary(customer));
            JOptionPane.showMessageDialog(this, "Wallet added.");
        } catch (InvalidInputException ex) {
            error(ex.getMessage());
        }
    }

    private void removeCustomer() {
        if (!hasSelectedCustomer()) {
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this, "Remove selected wallet?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            customerRepository.removeByPhone(selectedCustomer.getPhoneNumber());
            clearForm();
            refreshCustomers(customerRepository.search(searchField.getText()));
            receiptArea.setText("");
        }
    }

    private void processTransaction() {
        if (!hasSelectedCustomer()) {
            return;
        }
        try {
            String type = String.valueOf(transactionTypeBox.getSelectedItem());
            double amount = ((Number) amountSpinner.getValue()).doubleValue();
            String note = noteField.getText();
            if ("Deposit".equals(type)) {
                lastTransaction = transactionService.deposit(selectedCustomer, amount, note);
            } else if ("Withdrawal".equals(type)) {
                lastTransaction = transactionService.withdraw(selectedCustomer, amount, note);
            } else {
                Customer receiver = customerRepository.findByPhone(receiverPhoneField.getText())
                        .orElseThrow(() -> new InvalidInputException("Receiver phone number was not found."));
                lastTransaction = transactionService.transfer(selectedCustomer, receiver, amount, note);
            }
            refreshCustomers(customerRepository.search(searchField.getText()));
            refreshHistory();
            receiptArea.setText(receiptFormatter.format(lastTransaction, selectedCustomer));
            JOptionPane.showMessageDialog(this, "Transaction successful.");
        } catch (InvalidInputException ex) {
            error(ex.getMessage());
        }
    }

    private void saveReceipt() {
        if (lastTransaction == null) {
            error("Process a transaction before saving a receipt.");
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File(lastTransaction.getReference() + "-receipt.txt"));
        int option = chooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                Files.writeString(chooser.getSelectedFile().toPath(), receiptArea.getText());
                JOptionPane.showMessageDialog(this, "Receipt saved.");
            } catch (IOException ex) {
                error("Could not save receipt: " + ex.getMessage());
            }
        }
    }

    private void loadSelectedCustomer() {
        int row = customerTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        String phone = String.valueOf(customerTableModel.getValueAt(row, 0));
        customerRepository.findByPhone(phone).ifPresent(customer -> {
            selectedCustomer = customer;
            idField.setText(customer.getId());
            idField.setEditable(false);
            nameField.setText(customer.getFullName());
            phoneField.setText(customer.getPhoneNumber());
            phoneField.setEditable(false);
            nationalIdField.setText(customer.getNationalId());
            networkBox.setSelectedItem(customer.getWallet().getNetworkProvider());
            openingBalanceSpinner.setValue(customer.getWallet().getBalance());
            receiptArea.setText(receiptFormatter.walletSummary(customer));
        });
    }

    private void refreshCustomers(List<Customer> customers) {
        customerTableModel.setRowCount(0);
        for (Customer customer : customers) {
            customerTableModel.addRow(new Object[]{
                    customer.getPhoneNumber(),
                    customer.getFullName(),
                    customer.getWallet().getNetworkProvider().getLabel(),
                    customer.getNationalId(),
                    String.format("GHS %.2f", customer.getWallet().getBalance()),
                    customer.getWallet().isActive() ? "Active" : "Inactive"
            });
        }
    }

    private void refreshHistory() {
        historyTableModel.setRowCount(0);
        for (Transaction transaction : transactionService.getHistory()) {
            historyTableModel.addRow(new Object[]{
                    transaction.getReference(),
                    transaction.getType(),
                    transaction.getSourcePhone(),
                    transaction.getDestinationPhone(),
                    String.format("GHS %.2f", transaction.getAmount()),
                    String.format("GHS %.2f", transaction.getFee()),
                    transaction.getStatus()
            });
        }
    }

    private void clearForm() {
        selectedCustomer = null;
        idField.setEditable(true);
        phoneField.setEditable(true);
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        nationalIdField.setText("");
        networkBox.setSelectedIndex(0);
        openingBalanceSpinner.setValue(50.0);
        receiverPhoneField.setText("");
        noteField.setText("");
        customerTable.clearSelection();
    }

    private boolean hasSelectedCustomer() {
        if (selectedCustomer == null) {
            error("Select a customer wallet first.");
            return false;
        }
        return true;
    }

    private JPanel page() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AppTheme.BACKGROUND);
        return panel;
    }

    private void addLoginField(JPanel panel, int row, String text, JTextField input) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.BODY.deriveFont(java.awt.Font.BOLD));
        label.setForeground(AppTheme.TEXT);

        GridBagConstraints labelC = new GridBagConstraints();
        labelC.gridx = 0;
        labelC.gridy = row;
        labelC.weightx = 1.0;
        labelC.fill = GridBagConstraints.HORIZONTAL;
        labelC.anchor = GridBagConstraints.WEST;
        labelC.insets = new Insets(0, 0, 6, 0);
        panel.add(label, labelC);

        input.setFont(AppTheme.BODY);
        GridBagConstraints inputC = new GridBagConstraints();
        inputC.gridx = 0;
        inputC.gridy = row + 1;
        inputC.weightx = 1.0;
        inputC.fill = GridBagConstraints.HORIZONTAL;
        inputC.insets = new Insets(0, 0, 16, 0);
        panel.add(input, inputC);
    }

    private void row(JPanel panel, int row, Component label, Component input) {
        GridBagConstraints labelC = new GridBagConstraints();
        labelC.gridx = 0;
        labelC.gridy = row;
        labelC.anchor = GridBagConstraints.WEST;
        labelC.insets = new Insets(7, 7, 7, 12);
        if (input != null) {
            label.setFont(AppTheme.BODY.deriveFont(java.awt.Font.BOLD));
        }
        if (label instanceof JLabel) {
            ((JLabel) label).setHorizontalAlignment(SwingConstants.LEFT);
        }
        panel.add(label, labelC);

        if (input != null) {
            input.setFont(AppTheme.BODY);
            GridBagConstraints inputC = new GridBagConstraints();
            inputC.gridx = 1;
            inputC.gridy = row;
            inputC.weightx = 1.0;
            inputC.fill = GridBagConstraints.HORIZONTAL;
            inputC.insets = new Insets(7, 7, 7, 7);
            panel.add(input, inputC);
        }
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Transaction Error", JOptionPane.ERROR_MESSAGE);
    }

    private static final class ScrollablePanel extends JPanel implements javax.swing.Scrollable {
        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(java.awt.Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(java.awt.Rectangle visibleRect, int orientation, int direction) {
            return 100;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
