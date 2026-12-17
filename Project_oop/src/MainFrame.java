

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MainFrame extends JFrame {

    private LibraryManager manager = new LibraryManager();

    private DefaultListModel<LibraryItem> listModel =
            new DefaultListModel<>();

    private JList<LibraryItem> itemList =
            new JList<>(listModel);

    public MainFrame() {

        setTitle("Library Management System");
        setSize(850, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel(
                "Library Management System",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        itemList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(itemList);

        JButton addBookButton = new JButton("Add Book");
        JButton addMagazineButton = new JButton("Add Magazine");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JButton feeButton = new JButton("Calculate Late Fee");

        addBookButton.addActionListener(e -> addBook());

        addMagazineButton.addActionListener(e -> addMagazine());

        borrowButton.addActionListener(e -> borrowSelectedItem());

        returnButton.addActionListener(e -> returnSelectedItem());

        feeButton.addActionListener(e -> calculateFee());

        JPanel buttonsPanel = new JPanel();

        buttonsPanel.add(addBookButton);
        buttonsPanel.add(addMagazineButton);
        buttonsPanel.add(borrowButton);
        buttonsPanel.add(returnButton);
        buttonsPanel.add(feeButton);

        setLayout(new BorderLayout(10, 10));

        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);
    }

    // Add Book
    private void addBook() {

        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {
                "Book Name:", titleField,
                "Author:", authorField,
                "Publication Date (yyyy-MM-dd):", dateField
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Add Book",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        if (title.isEmpty() || author.isEmpty()
                || dateField.getText().trim().isEmpty()) {

            showMessage("Please fill in all fields.");
            return;
        }

        try {

            LocalDate date = LocalDate.parse(
                    dateField.getText().trim()
            );

            Book book = new Book(title, author, date);

            manager.addItem(book);

            refreshList();

            showMessage("Book added successfully.");

        } catch (DateTimeParseException e) {

            showMessage("Invalid date! Use yyyy-MM-dd.");
        }
    }

    // Add Magazine
    private void addMagazine() {

        JTextField titleField = new JTextField();
        JTextField publisherField = new JTextField();
        JTextField issueField = new JTextField();
        JTextField dateField = new JTextField();

        Object[] fields = {
                "Magazine Name:", titleField,
                "Publisher:", publisherField,
                "Issue Number:", issueField,
                "Publication Date (yyyy-MM-dd):", dateField
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Add Magazine",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String title = titleField.getText().trim();
            String publisher = publisherField.getText().trim();

            int issue = Integer.parseInt(
                    issueField.getText().trim()
            );

            LocalDate date = LocalDate.parse(
                    dateField.getText().trim()
            );

            if (title.isEmpty() || publisher.isEmpty() || issue <= 0) {
                showMessage("Enter valid data.");
                return;
            }

            Magazine magazine = new Magazine(
                    title, publisher, issue, date
            );

            manager.addItem(magazine);

            refreshList();

            showMessage("Magazine added successfully.");

        } catch (NumberFormatException e) {

            showMessage("Invalid issue number.");

        } catch (DateTimeParseException e) {

            showMessage("Invalid date! Use yyyy-MM-dd.");
        }
    }

    // Borrow Item
    private void borrowSelectedItem() {

        LibraryItem selected = itemList.getSelectedValue();

        if (selected == null) {
            showMessage("Please select an item first.");
            return;
        }

        if (manager.borrowItem(selected)) {

            refreshList();
            showMessage("Item borrowed successfully.");

        } else {

            showMessage("This item is already borrowed.");
        }
    }

    // Return Item
    private void returnSelectedItem() {

        LibraryItem selected = itemList.getSelectedValue();

        if (selected == null) {
            showMessage("Please select an item first.");
            return;
        }

        if (manager.returnItem(selected)) {

            refreshList();
            showMessage("Item returned successfully.");

        } else {

            showMessage("This item is not borrowed.");
        }
    }

    // Calculate Late Fee
    private void calculateFee() {

        LibraryItem selected = itemList.getSelectedValue();

        if (selected == null) {
            showMessage("Please select an item first.");
            return;
        }

        String input = JOptionPane.showInputDialog(
                this, "Enter late days:"
        );

        if (input == null) {
            return;
        }

        try {

            int days = Integer.parseInt(input.trim());

            if (days < 0) {
                showMessage("Days cannot be negative.");
                return;
            }

            double fee = selected.calculateLateFee(days);

            showMessage("Late Fee = " + fee);

        } catch (NumberFormatException e) {

            showMessage("Enter a valid number.");
        }
    }

    // Refresh List
    private void refreshList() {

        listModel.clear();

        for (LibraryItem item : manager.getItems()) {
            listModel.addElement(item);
        }
    }

    // Show Message
    private void showMessage(String message) {

        JOptionPane.showMessageDialog(this, message);
    }
}