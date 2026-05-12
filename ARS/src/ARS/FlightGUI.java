package ARS;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.*;
import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableModel;

public class FlightGUI extends JFrame implements MouseListener {

    JPanel mainPanel;
    JScrollBar verticalScrollBar, horizontalScrollBar;
    JLabel internationalHeadingLabel, domesticHeadingLabel;
    JScrollPane internationalScrollPane, domesticScrollPane;
    public JTable internationalFlightTable, domesticFlightTable;
    public DefaultTableModel internationalTableModel, domesticTableModel;
    ImageIcon Icon;
    Connection con;
    JButton backButton;

    public FlightGUI() {
        setTitle("Flight Details");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Icon = new ImageIcon(ClassLoader.getSystemResource("Icons/PurpPlane.png"));
        setIconImage(Icon.getImage());

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        backButton = new JButton("Back");
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusable(false);
        backButton.addMouseListener(this);

        internationalHeadingLabel = new JLabel("International Flights");
        internationalHeadingLabel.setFont(new Font("Arial", Font.BOLD, 24));
        internationalHeadingLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        internationalTableModel = createTableModel();
        internationalFlightTable = new JTable(internationalTableModel);
        internationalScrollPane = createScrollPane(internationalFlightTable);

        domesticHeadingLabel = new JLabel("Domestic Flights");
        domesticHeadingLabel.setFont(new Font("Arial", Font.BOLD, 24));
        domesticHeadingLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        domesticTableModel = createTableModel();
        domesticFlightTable = new JTable(domesticTableModel);
        domesticScrollPane = createScrollPane(domesticFlightTable);

        mainPanel.add(internationalHeadingLabel);
        mainPanel.add(internationalScrollPane);
        mainPanel.add(domesticHeadingLabel);
        mainPanel.add(domesticScrollPane);

        add(new JScrollPane(mainPanel), BorderLayout.CENTER);

        // Create a panel to hold the back button and add it to the bottom
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);

        // Load flight data from the database
        loadFlightData();
    }

    public DefaultTableModel createTableModel() {
        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.addColumn("Flight Number");
        tableModel.addColumn("Airline");
        tableModel.addColumn("Origin");
        tableModel.addColumn("Destination");
        tableModel.addColumn("Departure Time");
        tableModel.addColumn("Arrival Time");
        tableModel.addColumn("Price");
        return tableModel;
    }

    public JScrollPane createScrollPane(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        customizeScrollBar(scrollPane);
        return scrollPane;
    }

    public void customizeScrollBar(JScrollPane scrollPane) {
        verticalScrollBar = scrollPane.getVerticalScrollBar();
        horizontalScrollBar = scrollPane.getHorizontalScrollBar();

        BasicScrollBarUI customScrollBarUI = new BasicScrollBarUI() {
            @Override
            public void configureScrollBarColors() {
                this.thumbColor = Color.DARK_GRAY;
                this.trackColor = Color.LIGHT_GRAY;
            }

            @Override
            public JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            public JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            public JButton createZeroButton() {
                JButton button = new JButton();
                Dimension zeroDim = new Dimension(0, 0);
                button.setPreferredSize(zeroDim);
                button.setMinimumSize(zeroDim);
                button.setMaximumSize(zeroDim);
                return button;
            }
        };

        verticalScrollBar.setUI(customScrollBarUI);
        horizontalScrollBar.setUI(customScrollBarUI);
    }

    public void loadFlightData() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            Statement stmt = con.createStatement();

            // Load international flights
            String intQuery = "SELECT * FROM intflights";
            ResultSet intRs = stmt.executeQuery(intQuery);
            while (intRs.next()) {
                String flightID = intRs.getString("flightid");
                String airline = intRs.getString("airline");
                String origin = intRs.getString("origin");
                String destination = intRs.getString("destination");
                String departureTime = intRs.getString("deptime");
                String arrivalTime = intRs.getString("arrtime");
                String price = intRs.getString("price");

                internationalTableModel.addRow(new Object[]{flightID, airline, origin, destination, departureTime, arrivalTime, price});
            }

            // Load domestic flights
            String domQuery = "SELECT * FROM domflights";
            ResultSet domRs = stmt.executeQuery(domQuery);
            while (domRs.next()) {
                String flightID = domRs.getString("flightid");
                String airline = domRs.getString("airline");
                String origin = domRs.getString("origin");
                String destination = domRs.getString("destination");
                String departureTime = domRs.getString("deptime");
                String arrivalTime = domRs.getString("arrtime");
                String price = domRs.getString("price");

                domesticTableModel.addRow(new Object[]{flightID, airline, origin, destination, departureTime, arrivalTime, price});
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "SQL Exception: " + e.getMessage());
        }
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == backButton) {
            dispose();
            // mplement the following line to navigate to the dashboard 
            new Dashboard();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mousePressed'");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mouseReleased'");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == backButton) {
            backButton.setBackground(Color.DARK_GRAY);
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource() == backButton) {
            backButton.setBackground(Color.RED);
        }
    }
}
