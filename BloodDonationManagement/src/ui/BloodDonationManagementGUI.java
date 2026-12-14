
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Donor;
import model.BloodRequest;
import service.BloodDonationService;

public class BloodDonationManagementGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtAge;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private JTextField txtBloodGroup;
    private JTextField txtCity;

    private JTable donorTable;
    private DefaultTableModel tableModel;

    private BloodDonationService service;

    public BloodDonationManagementGUI() {

        service = new BloodDonationService();

        setTitle("Blood Donation Management System");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "BLOOD DONATION MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Donor information form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        formPanel.setBorder(
            BorderFactory.createTitledBorder("Donor Information")
        );

        formPanel.add(new JLabel("Donor ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Age:"));
        txtAge = new JTextField();
        formPanel.add(txtAge);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Blood Group:"));
        txtBloodGroup = new JTextField();
        formPanel.add(txtBloodGroup);

        formPanel.add(new JLabel("City:"));
        txtCity = new JTextField();
        formPanel.add(txtCity);

        // Donor table
        String[] columns = {
            "Donor ID", "Name", "Age", "Phone",
            "Email", "Blood Group", "City"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        donorTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(donorTable);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Donor Records")
        );

        JPanel centerPanel = new JPanel(
            new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(
            new GridLayout(2, 4, 10, 10)
        );

        JButton btnAdd = new JButton("Add Donor");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search ID");
        JButton btnGroup = new JButton("Search Blood Group");
        JButton btnRequest = new JButton("Blood Request");
        JButton btnRequests = new JButton("View Requests");
        JButton btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnGroup);
        buttonPanel.add(btnRequest);
        buttonPanel.add(btnRequests);
        buttonPanel.add(btnClear);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

       
        btnAdd.addActionListener(e -> addDonor());

        btnUpdate.addActionListener(e -> updateDonor());

        btnDelete.addActionListener(e -> deleteDonor());

        btnSearch.addActionListener(e -> searchDonor());

        btnGroup.addActionListener(e -> searchByGroup());

        btnRequest.addActionListener(e -> createRequest());

        btnRequests.addActionListener(e -> viewRequests());

        btnClear.addActionListener(e -> clearFields());
        donorTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedDonor();
            }
        });

        setVisible(true);
    }

    // Add donor
    private void addDonor() {

        if (!validateFields()) {
            return;
        }

        try {

            Donor donor = getDonorFromFields();

            boolean added = service.addDonor(donor);

            if (added) {

                refreshTable();

                JOptionPane.showMessageDialog(
                    this, "Donor added successfully!"
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Donor ID already exists!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid age."
            );
        }
    }

    // Search donor by ID
    private void searchDonor() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter Donor ID."
            );
            return;
        }

        Donor d = service.searchDonor(id);

        if (d != null) {

            loadDonor(d);

            JOptionPane.showMessageDialog(
                this, "Donor found successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                this, "Donor not found!"
            );
        }
    }

    // Search by blood group
    private void searchByGroup() {

        String group = txtBloodGroup.getText().trim();

        if (group.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter Blood Group."
            );
            return;
        }

        tableModel.setRowCount(0);

        for (Donor d : service.searchByBloodGroup(group)) {
            addRow(d);
        }

        if (tableModel.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                this, "No donor found for this blood group."
            );
        }
    }

    // Update donor
    private void updateDonor() {

        if (!validateFields()) {
            return;
        }

        try {

            String id = txtId.getText().trim();
            Donor donor = getDonorFromFields();

            boolean updated = service.updateDonor(
                id,
                donor.getName(),
                donor.getAge(),
                donor.getPhone(),
                donor.getEmail(),
                donor.getBloodGroup(),
                donor.getCity()
            );

            if (updated) {

                refreshTable();

                JOptionPane.showMessageDialog(
                    this, "Donor updated successfully!"
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Donor not found!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid age."
            );
        }
    }

    // Delete donor
    private void deleteDonor() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter Donor ID."
            );
            return;
        }

        Donor d = service.searchDonor(id);

        if (d == null) {
            JOptionPane.showMessageDialog(
                this, "Donor not found!"
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this donor?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            service.deleteDonor(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Donor deleted successfully!"
            );

            clearFields();
        }
    }

    // Create blood request
    private void createRequest() {

        JTextField name = new JTextField();
        JTextField group = new JTextField();
        JTextField phone = new JTextField();
        JTextField city = new JTextField();

        Object[] fields = {
            "Requester Name:", name,
            "Blood Group:", group,
            "Phone:", phone,
            "City:", city
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Create Blood Request",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (name.getText().trim().isEmpty()
                || group.getText().trim().isEmpty()
                || phone.getText().trim().isEmpty()
                || city.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill in all request fields."
                );

                return;
            }

            BloodRequest request = new BloodRequest(
                name.getText().trim(),
                group.getText().trim(),
                phone.getText().trim(),
                city.getText().trim()
            );

            service.addRequest(request);

            JOptionPane.showMessageDialog(
                this, "Blood request submitted successfully!"
            );
        }
    }

    // View all requests
    private void viewRequests() {

        StringBuilder result = new StringBuilder();

        for (BloodRequest r : service.getAllRequests()) {

            result.append("Name: ")
                  .append(r.getRequesterName())
                  .append("\nBlood Group: ")
                  .append(r.getBloodGroup())
                  .append("\nPhone: ")
                  .append(r.getPhone())
                  .append("\nCity: ")
                  .append(r.getCity())
                  .append("\n----------------------\n");
        }

        if (result.length() == 0) {
            result.append("No blood requests available.");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "Blood Requests",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Get donor information from form
    private Donor getDonorFromFields() {

        return new Donor(
            txtId.getText().trim(),
            txtName.getText().trim(),
            Integer.parseInt(txtAge.getText().trim()),
            txtPhone.getText().trim(),
            txtEmail.getText().trim(),
            txtBloodGroup.getText().trim(),
            txtCity.getText().trim()
        );
    }

    // Load donor into form
    private void loadDonor(Donor d) {

        txtId.setText(d.getDonorId());
        txtName.setText(d.getName());
        txtAge.setText(String.valueOf(d.getAge()));
        txtPhone.setText(d.getPhone());
        txtEmail.setText(d.getEmail());
        txtBloodGroup.setText(d.getBloodGroup());
        txtCity.setText(d.getCity());
    }

    // Refresh table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Donor d : service.getAllDonors()) {
            addRow(d);
        }
    }

    // Add one donor to table
    private void addRow(Donor d) {

        Object[] row = {
            d.getDonorId(),
            d.getName(),
            d.getAge(),
            d.getPhone(),
            d.getEmail(),
            d.getBloodGroup(),
            d.getCity()
        };

        tableModel.addRow(row);
    }

    // Load selected donor
    private void loadSelectedDonor() {

        int row = donorTable.getSelectedRow();

        if (row >= 0) {

            txtId.setText(
                tableModel.getValueAt(row, 0).toString()
            );

            txtName.setText(
                tableModel.getValueAt(row, 1).toString()
            );

            txtAge.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            txtPhone.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            txtEmail.setText(
                tableModel.getValueAt(row, 4).toString()
            );

            txtBloodGroup.setText(
                tableModel.getValueAt(row, 5).toString()
            );

            txtCity.setText(
                tableModel.getValueAt(row, 6).toString()
            );
        }
    }

    // Validate fields
    private boolean validateFields() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String age = txtAge.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String group = txtBloodGroup.getText().trim();
        String city = txtCity.getText().trim();

        if (id.isEmpty() || name.isEmpty()
            || age.isEmpty() || phone.isEmpty()
            || email.isEmpty() || group.isEmpty()
            || city.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all fields."
            );

            return false;
        }

        try {

            int a = Integer.parseInt(age);

            if (a <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Age must be a positive number."
                );
                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid age."
            );

            return false;
        }

        String[] validGroups = {
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        boolean valid = false;

        for (String g : validGroups) {

            if (g.equalsIgnoreCase(group)) {
                valid = true;
                break;
            }
        }

        if (!valid) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid blood group."
            );

            return false;
        }

        return true;
    }
    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtBloodGroup.setText("");
        txtCity.setText("");

        donorTable.clearSelection();

        refreshTable();
    }
}
