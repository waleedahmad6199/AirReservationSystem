package ARS;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class FlightBookingFrame extends JFrame implements ActionListener {

    private JLabel headingLabel, customerIDLabel, usernameLabel, emailLabel, ageLabel, passportLabel, message;
    private JTextField customerIDText;
    private JButton searchButton;
    private JLabel sourceLabel, destinationLabel;
    private JRadioButton domesticRadioButton, internationalRadioButton;
    private JComboBox<String> sourceComboBox, destinationComboBox;
    private JButton submitButton, bookTicketButton, backButton;
    private JTable flightTable;
    private DefaultTableModel tableModel;
    private JLabel selectedFlightIdLabel, selectedAirlineLabel, selectedOriginLabel, selectedDestinationLabel, selectedDepartureLabel, selectedArrivalLabel, selectedPriceLabel;
    private JLabel selectedCustomerIDLabel, selectedUsernameLabel, selectedEmailLabel, selectedAgeLabel, selectedPassportLabel;
    private ImageIcon title;
    public FlightBookingFrame() {
        setTitle("Flight Booking");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen
        setResizable(false);
        setLayout(null);
        // title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        // setIconImage(title.getImage());


        // Background color
        getContentPane().setBackground(new Color(240, 248, 255));

        // Heading
        headingLabel = new JLabel("Ticket Booking", JLabel.CENTER);
        headingLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
        headingLabel.setBounds(0, 10, 1280, 40);
        add(headingLabel);

        // Customer ID and Search
        customerIDLabel = new JLabel("Customer ID:");
        customerIDLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        customerIDLabel.setBounds(50, 70, 150, 30);

        customerIDText = new JTextField();
        customerIDText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        customerIDText.setBounds(200, 70, 150, 30);

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        searchButton.setBounds(250, 120, 100, 30);
        searchButton.setBackground(new Color(30, 144, 255));
        searchButton.setForeground(Color.WHITE);
        searchButton.addActionListener(this);

        message = new JLabel();
        message.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        message.setBounds(50, 110, 700, 30);
        message.setForeground(Color.RED);

        // Flight Selection
        domesticRadioButton = new JRadioButton("Domestic");
        domesticRadioButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        domesticRadioButton.setBounds(50, 160, 150, 30);

        internationalRadioButton = new JRadioButton("International");
        internationalRadioButton.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        internationalRadioButton.setBounds(200, 160, 150, 30);



        ButtonGroup flightTypeGroup = new ButtonGroup();
        flightTypeGroup.add(domesticRadioButton);
        flightTypeGroup.add(internationalRadioButton);



        sourceLabel = new JLabel("Select Source:");
        sourceLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        sourceLabel.setBounds(50, 210, 200, 30);

        sourceComboBox = new JComboBox<>();
        sourceComboBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        sourceComboBox.setBounds(200, 210, 200, 30);
        sourceComboBox.addItem("Select Source");
        sourceComboBox.addItem("Islamabad");
        sourceComboBox.addItem("Karachi");
        sourceComboBox.addItem("Lahore");
        sourceComboBox.addItem("Peshawar");
        sourceComboBox.addItem("Quetta");

        destinationLabel = new JLabel("Select Destination:");
        destinationLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        destinationLabel.setBounds(50, 260, 200, 30);

        domesticRadioButton.addActionListener(this);
        internationalRadioButton.addActionListener(this);

        destinationComboBox = new JComboBox<>();
        destinationComboBox.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        destinationComboBox.setBounds(200, 260, 200, 30);
        destinationComboBox.addItem("Select Destination");
        destinationComboBox.addItem("Islamabad");
        destinationComboBox.addItem("Karachi");
        destinationComboBox.addItem("Lahore");
        destinationComboBox.addItem("Peshawar");
        destinationComboBox.addItem("Quetta");

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        submitButton.setBounds(50, 310, 100, 30);
        submitButton.setBackground(new Color(30, 144, 255));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusable(false);
        submitButton.addActionListener(this);

        // Flight Table
        flightTable = new JTable();
        flightTable.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        flightTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(flightTable);
        scrollPane.setBounds(450, 70, 800, 300);
        add(scrollPane);

        tableModel = new DefaultTableModel();
        flightTable.setModel(tableModel);
        tableModel.addColumn("Flight ID");
        tableModel.addColumn("Airline");
        tableModel.addColumn("Origin");
        tableModel.addColumn("Destination");
        tableModel.addColumn("Departure Time");
        tableModel.addColumn("Arrival Time");
        tableModel.addColumn("Price");

        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(null);
        detailsPanel.setBounds(50, 360, 1200, 300);
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Selected Flight and Customer Details"));
        detailsPanel.setBackground(new Color(224, 255, 255));
        add(detailsPanel);

        selectedCustomerIDLabel = new JLabel("Customer ID: ");
        selectedCustomerIDLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedCustomerIDLabel.setBounds(20, 30, 360, 30);
        detailsPanel.add(selectedCustomerIDLabel);

        selectedFlightIdLabel = new JLabel("Flight ID: ");
        selectedFlightIdLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedFlightIdLabel.setBounds(20, 70, 360, 30);
        detailsPanel.add(selectedFlightIdLabel);

        selectedAirlineLabel = new JLabel("Airline: ");
        selectedAirlineLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedAirlineLabel.setBounds(20, 110, 360, 30);
        detailsPanel.add(selectedAirlineLabel);

        selectedOriginLabel = new JLabel("Origin: ");
        selectedOriginLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedOriginLabel.setBounds(20, 150, 360, 30);
        detailsPanel.add(selectedOriginLabel);

        selectedDestinationLabel = new JLabel("Destination: ");
        selectedDestinationLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedDestinationLabel.setBounds(20, 190, 360, 30);
        detailsPanel.add(selectedDestinationLabel);

        selectedDepartureLabel = new JLabel("Departure Time: ");
        selectedDepartureLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedDepartureLabel.setBounds(20, 230, 360, 30);
        detailsPanel.add(selectedDepartureLabel);

        selectedArrivalLabel = new JLabel("Arrival Time: ");
        selectedArrivalLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedArrivalLabel.setBounds(420, 30, 360, 30);
        detailsPanel.add(selectedArrivalLabel);

        selectedPriceLabel = new JLabel("Price: ");
        selectedPriceLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedPriceLabel.setBounds(420, 70, 360, 30);
        detailsPanel.add(selectedPriceLabel);

        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        usernameLabel.setBounds(420, 110, 150, 30);
        detailsPanel.add(usernameLabel);

        selectedUsernameLabel = new JLabel();
        selectedUsernameLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedUsernameLabel.setBounds(570, 110, 200, 30);
        detailsPanel.add(selectedUsernameLabel);

        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        emailLabel.setBounds(420, 150, 150, 30);
        detailsPanel.add(emailLabel);

        selectedEmailLabel = new JLabel();
        selectedEmailLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedEmailLabel.setBounds(570, 150, 200, 30);
        detailsPanel.add(selectedEmailLabel);

        ageLabel = new JLabel("Age:");
        ageLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        ageLabel.setBounds(420, 190, 150, 30);
        detailsPanel.add(ageLabel);

        selectedAgeLabel = new JLabel();
        selectedAgeLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedAgeLabel.setBounds(570, 190, 200, 30);
        detailsPanel.add(selectedAgeLabel);

        passportLabel = new JLabel("Passport:");
        passportLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        passportLabel.setBounds(420, 230, 150, 30);
        detailsPanel.add(passportLabel);

        selectedPassportLabel = new JLabel();
        selectedPassportLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        selectedPassportLabel.setBounds(570, 230, 200, 30);
        detailsPanel.add(selectedPassportLabel);

        // Adding action listeners
        flightTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int selectedRow = flightTable.getSelectedRow();
                if (selectedRow != -1) {
                    String flightId = tableModel.getValueAt(selectedRow, 0).toString();
                    String airline = tableModel.getValueAt(selectedRow, 1).toString();
                    String origin = tableModel.getValueAt(selectedRow, 2).toString();
                    String destination = tableModel.getValueAt(selectedRow, 3).toString();
                    String departureTime = tableModel.getValueAt(selectedRow, 4).toString();
                    String arrivalTime = tableModel.getValueAt(selectedRow, 5).toString();
                    String price = tableModel.getValueAt(selectedRow, 6).toString();

                    selectedFlightIdLabel.setText("Flight ID: " + flightId);
                    selectedAirlineLabel.setText("Airline: " + airline);
                    selectedOriginLabel.setText("Origin: " + origin);
                    selectedDestinationLabel.setText("Destination: " + destination);
                    selectedDepartureLabel.setText("Departure Time: " + departureTime);
                    selectedArrivalLabel.setText("Arrival Time: " + arrivalTime);
                    selectedPriceLabel.setText("Price: " + price);
                }
            }
        });

        // Book Ticket Button
        bookTicketButton = new JButton("Book Ticket");
        bookTicketButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        bookTicketButton.setBounds(1070, 680, 150, 40);
        bookTicketButton.setBackground(new Color(34, 139, 34));
        bookTicketButton.setForeground(Color.WHITE);
        bookTicketButton.addActionListener(this);

        // Back Button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        backButton.setBounds(60, 680, 150, 40);
        backButton.setBackground(new Color(220, 20, 60));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(this);

        add(customerIDLabel);
        add(customerIDText);
        add(searchButton);
        add(message);
        add(domesticRadioButton);
        add(internationalRadioButton);
        add(sourceLabel);
        add(sourceComboBox);
        add(destinationLabel);
        add(destinationComboBox);
        add(submitButton);
        add(bookTicketButton);
        add(backButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String customerID = customerIDText.getText();
            if (customerID.isEmpty()) {
                message.setText("Please enter Customer ID.");
                return;
            }

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                PreparedStatement pre = con.prepareStatement("SELECT ID, username, email, age, passport FROM cusignup WHERE ID=?");
                pre.setString(1, customerID);
                ResultSet rs = pre.executeQuery();

                if (rs.next()) {
                    selectedCustomerIDLabel.setText("Customer ID: " + rs.getString("ID"));
                    selectedUsernameLabel.setText(rs.getString("username"));
                    selectedEmailLabel.setText(rs.getString("email"));
                    selectedAgeLabel.setText(rs.getString("age"));
                    selectedPassportLabel.setText(rs.getString("passport"));
                    message.setText("");
                } else {
                    message.setText("Customer ID not found.");
                }
                con.close();
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                message.setText("Error: " + ex.getMessage());
            }
        } if (e.getSource() == domesticRadioButton || e.getSource() == internationalRadioButton) {
            // Clear destinationComboBox
            destinationComboBox.removeAllItems();
            // Populate destinationComboBox based on selected flight type
            if (domesticRadioButton.isSelected()) {
                destinationComboBox.addItem("Islamabad");
                destinationComboBox.addItem("Karachi");
                destinationComboBox.addItem("Lahore");
                destinationComboBox.addItem("Peshawar");
                destinationComboBox.addItem("Quetta");
            } else if (internationalRadioButton.isSelected()) {
                destinationComboBox.addItem("New York");
                destinationComboBox.addItem("London");
                destinationComboBox.addItem("Paris");
                destinationComboBox.addItem("Dubai");
                destinationComboBox.addItem("Singapore");
            }
        } else if (e.getSource() == submitButton) {
            String source = (String) sourceComboBox.getSelectedItem();
            String destination = (String) destinationComboBox.getSelectedItem();
            if (source != null && destination != null && !source.equals("Select Source") && !destination.equals("Select Destination")) {
                displayFlightDetails(source, destination);
            } else {
                JOptionPane.showMessageDialog(this, "Please select source and destination", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void displayFlightDetails(String source, String destination) {
        String url = "jdbc:mysql://localhost:3306/ars";
        String user = "root";
        String password = "";

        String tableName = domesticRadioButton.isSelected() ? "domflights" : "intflights";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            String query = "SELECT flightid, airline, origin, destination, deptime, arrtime, price FROM " + tableName + " WHERE origin = ? AND destination = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, source);
                stmt.setString(2, destination);

                try (ResultSet rs = stmt.executeQuery()) {
                    tableModel.setRowCount(0); // Clear existing rows
                    if (rs.next()) {
                        do {
                            String flightId = rs.getString("flightid");
                            String airline = rs.getString("airline");
                            String origin = rs.getString("origin");
                            String dest = rs.getString("destination");
                            String departureTime = rs.getString("deptime");
                            String arrivalTime = rs.getString("arrtime");
                            double price = rs.getDouble("price");
                            // Add flight details to the table model
                            String[] rowData = {flightId, airline, origin, dest, departureTime, arrivalTime, String.valueOf(price)};
                            tableModel.addRow(rowData);
                        } while (rs.next());
                    } else {
                        JOptionPane.showMessageDialog(this, "No flights available from " + source + " to " + destination, "Flight Details", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}