package ARS;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

class FlightType extends JFrame implements ActionListener{
    ImageIcon title,backIcon;
    JLayeredPane pane;
    JLabel background,flightTypeLabel;
    JButton Back,DomesticFButton,InternationalFButton;

    public FlightType(){
        super("ARS Flight Type Selection"); 
        setSize(450,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
   
        pane=new JLayeredPane();
        pane.setBounds(0,0,450,250);
        pane.setLayout(null);

        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());  
        backIcon=new ImageIcon(ClassLoader.getSystemResource("Icons/selection.jpeg"));

        background=new JLabel(backIcon);
        background.setBounds(0,0,450,250);
        background.setOpaque(true);

        flightTypeLabel=new JLabel("Select Flight Type!");
        flightTypeLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        flightTypeLabel.setBounds(130,40,250,30);
        flightTypeLabel.setForeground(Color.WHITE);

        Back=new JButton("Back");
        Back.setBackground(new Color(0,0,0));
        Back.setForeground(Color.WHITE);
        Back.setBounds(40,155,100,30);
        Back.addActionListener(this);
        Back.setFocusable(false);

        InternationalFButton=new JButton("International");
        InternationalFButton.setBackground(new Color(0,0,0));
        InternationalFButton.setForeground(Color.WHITE);
        InternationalFButton.setBounds(260,115,130,30);
        InternationalFButton.addActionListener(this);
        InternationalFButton.setFocusable(false);

        DomesticFButton=new JButton("Domestic");
        DomesticFButton.setBackground(new Color(0,0,0));
        DomesticFButton.setForeground(Color.WHITE);
        DomesticFButton.setBounds(260,155,130,30);
        DomesticFButton.addActionListener(this);
        DomesticFButton.setFocusable(false);

        pane.add(InternationalFButton);
        pane.add(DomesticFButton);
        pane.add(Back);
        pane.add(flightTypeLabel);
        pane.add(background);
        add(pane);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==InternationalFButton){
            dispose();
            new International();
        }
        else if(e.getSource()==Back){
            dispose();
            new adminMain();
        }
        else if(e.getSource()==DomesticFButton){
            dispose();
            new Domestic();
        }
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
class International extends JFrame implements ActionListener {
    JTextField airlineField, originField, destinationField, departureTimeField, arrivalTimeField, priceField;
    JButton submitButton, clearButton;
    ImageIcon title;
    Connection con;
    Statement stm;
    PreparedStatement pre;
     JTextField flightIdField;
    JLabel airlineLabel, originLabel, destinationLabel, departureTimeLabel, arrivalTimeLabel, priceLabel;
    JLabel airlineDataLabel, originDataLabel, destinationDataLabel, departureTimeDataLabel, arrivalTimeDataLabel, priceDataLabel;
    JButton searchButton, removeButton,backButton;
    JLabel flightidLabel;
    
    public International() {
        // Set up the frame
        super("Airline Details Entry");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // Set layout to null for absolute positioning
        setResizable(false);
        setBackground(Color.BLACK);

        title=new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());

       
        JLabel titJLabel=new JLabel("International Flights");
        titJLabel.setForeground(Color.BLACK);
        titJLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        titJLabel.setBounds(300, 10, 300, 100);

        // Create labels and text fields
        JLabel fLabel = new JLabel("Flight ID:");
        fLabel.setBounds(20,150, 100, 30);
        fLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));

        JLabel addf=new JLabel("Add Flight");
        addf.setBounds(20, 100, 200, 50);
        addf.setFont(new Font("Times New Roman",Font.BOLD,30));
        addf.setForeground(Color.BLACK);

        JLabel removef=new JLabel("Remove Flight");
        removef.setBounds(440, 100, 200, 50);
        removef.setFont(new Font("Times New Roman",Font.BOLD,30));
        removef.setForeground(Color.BLACK);

        JLabel sepreation=new JLabel();
        sepreation.setBackground(Color.BLACK);  
        sepreation.setBounds(410, 100, 2, 550);
        sepreation.setOpaque(true);

        flightidLabel = new JLabel();
        flightidLabel.setBounds(230, 150, 150, 40);
        flightidLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        flightidLabel.setForeground(Color.red);
        autoID();

        JLabel airLabel = new JLabel("Airline:");
        airLabel.setBounds(20, 200, 100, 30);
        airLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        airlineField = new JTextField(20);
        airlineField.setBounds(170, 200, 200, 30);
        
        JLabel oriLabel = new JLabel("Origin:");
        oriLabel.setBounds(20, 250, 100, 30);
        oriLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        originField = new JTextField(20);
        originField.setBounds(170, 250, 200, 30);

        JLabel desLabel = new JLabel("Destination:");
        desLabel.setBounds(20, 300, 100, 30);
        desLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        destinationField = new JTextField(20);
        destinationField.setBounds(170, 300, 200, 30);

        JLabel depLabel = new JLabel("Departure Time:");
        depLabel.setBounds(20, 350, 150, 30);
        depLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        departureTimeField = new JTextField(20);
        departureTimeField.setBounds(170, 350, 200, 30);

        JLabel arrLabel = new JLabel("Arrival Time:");
        arrLabel.setBounds(20, 400, 150, 30);
        arrLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        arrivalTimeField = new JTextField(20);
        arrivalTimeField.setBounds(170, 400, 200, 30);

        JLabel pLabel = new JLabel("Price:");
        pLabel.setBounds(20, 450, 100, 30);
        pLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        priceField = new JTextField(20);
        priceField.setBounds(170, 450, 200, 30);

        // Create buttons


        JLabel flightIdInputLabel = new JLabel("Flight ID:");
        flightIdInputLabel.setBounds(480,150, 100, 30);
        flightIdInputLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        flightIdField = new JTextField(20);
        flightIdField.setBounds(580, 150, 200, 30);





        airlineLabel = new JLabel("Airline:");
        airlineLabel.setBounds(480, 200, 100, 30);
        airlineLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        airlineDataLabel = new JLabel();
        airlineDataLabel.setBounds(650, 200, 400, 40);
        airlineDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        airlineDataLabel.setForeground(Color.BLUE);

        originLabel = new JLabel("Origin:");
        originLabel.setBounds(480, 250, 100, 30);
        originLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        originDataLabel = new JLabel();
        originDataLabel.setBounds(650, 250, 400, 40);
        originDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        originDataLabel.setForeground(Color.BLUE);

        destinationLabel = new JLabel("Destination:");
        destinationLabel.setBounds(480, 300, 100, 30);
        destinationLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        destinationDataLabel = new JLabel();
        destinationDataLabel.setBounds(650, 300, 400, 40);
        destinationDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        destinationDataLabel.setForeground(Color.BLUE);

        departureTimeLabel = new JLabel("Departure Time:");
        departureTimeLabel.setBounds(480, 350, 150, 30);
        departureTimeLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        departureTimeDataLabel = new JLabel();
        departureTimeDataLabel.setBounds(650, 350, 400, 40);
        departureTimeDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        departureTimeDataLabel.setForeground(Color.BLUE);

        arrivalTimeLabel = new JLabel("Arrival Time:");
        arrivalTimeLabel.setBounds(480, 400, 150, 30);
        arrivalTimeLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        arrivalTimeDataLabel = new JLabel();
        arrivalTimeDataLabel.setBounds(650, 400, 400, 40);
        arrivalTimeDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        arrivalTimeDataLabel.setForeground(Color.BLUE);

        priceLabel = new JLabel("Price:");
        priceLabel.setBounds(480, 450, 100, 30);
        priceLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        priceDataLabel = new JLabel();
        priceDataLabel.setBounds(650, 450, 400, 40);
        priceDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        priceDataLabel.setForeground(Color.BLUE);

        // Create buttons
        submitButton = new JButton("Submit");
        submitButton.setBounds(270, 500, 100, 30);
        submitButton.addActionListener(this);
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusable(false);


        clearButton = new JButton("Clear");
        clearButton.setBounds(160, 500, 100, 30);
        clearButton.addActionListener(this);
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusable(false);


        searchButton = new JButton("Search");
        searchButton.setBounds(580, 500, 100, 30);
        searchButton.addActionListener(this);
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusable(false);


        removeButton = new JButton("Remove");
        removeButton.setBounds(680, 500, 100, 30);
        removeButton.addActionListener(this);
        removeButton.setBackground(Color.BLACK);
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusable(false);

        backButton = new JButton("Back");
        backButton.setBounds(20, 500, 70, 30);
        backButton.addActionListener(this);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusable(false);

        // Add components to the frame
        add(titJLabel);
        add(backButton);
        add(fLabel);
        add(addf);
        add(removef);
        add(flightIdInputLabel);
        add(flightIdField);
        add(airlineLabel);
        add(airlineDataLabel);
        add(originLabel);
        add(originDataLabel);
        add(destinationLabel);
        add(destinationDataLabel);
        add(departureTimeLabel);
        add(departureTimeDataLabel);
        add(arrivalTimeLabel);
        add(arrivalTimeDataLabel);
        add(priceLabel);
        add(priceDataLabel);
        add(searchButton);
        add(removeButton);
        add(sepreation);


        // Add components to the frame
        
        add(flightidLabel);
        add(airLabel);
        add(airlineField);
        add(oriLabel);
        add(originField);
        add(desLabel);
        add(destinationField);
        add(depLabel);
        add(departureTimeField);
        add(arrLabel);
        add(arrivalTimeField);
        add(pLabel);
        add(priceField);
        add(submitButton);
        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String flightId = flightIdField.getText();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                String query = "SELECT * FROM intflights WHERE flightid = ?";
                pre = con.prepareStatement(query);
                pre.setString(1, flightId);
                ResultSet rs = pre.executeQuery();
    
                if (rs.next()) {
                    airlineDataLabel.setText(rs.getString("airline"));
                    originDataLabel.setText(rs.getString("origin"));
                    destinationDataLabel.setText(rs.getString("destination"));
                    departureTimeDataLabel.setText(rs.getString("deptime"));
                    arrivalTimeDataLabel.setText(rs.getString("arrtime"));
                    priceDataLabel.setText(rs.getString("price"));
                } else {
                    JOptionPane.showMessageDialog(this, "Flight not found.");
                    clearLabels();
                }
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }

        else if (e.getSource() == removeButton) {
           
            String flightId = flightIdField.getText();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                String query = "DELETE FROM intflights WHERE flightid = ?";
                pre = con.prepareStatement(query);
                pre.setString(1, flightId);
                int rowsAffected = pre.executeUpdate();
    
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Flight removed successfully.");
                    clearLabels();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to remove flight. Flight ID not found.");
                }
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
        else if(e.getSource()==backButton){
            new FlightType();
            dispose();
        }
        else if (e.getSource() == submitButton) {
            // Handle the submit action
            String flightID = flightidLabel.getText();
            String airline = airlineField.getText();
            String origin = originField.getText();
            String destination = destinationField.getText();
            String departureTime = departureTimeField.getText();
            String arrivalTime = arrivalTimeField.getText();
            String price = priceField.getText();

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                pre = con.prepareStatement("INSERT INTO intFlights (flightid, airline, origin, destination, depTime, arrTime, price) VALUES (?, ?, ?, ?, ?, ?, ?)");
                if(flightID.isEmpty()||airline.isEmpty()||origin.isEmpty()||destination.isEmpty()||departureTime.isEmpty()||arrivalTime.isEmpty()||price.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Please enter all details."); 
                }
                else{
                pre.setString(1, flightID);
                pre.setString(2, airline);
                pre.setString(3, origin);
                pre.setString(4, destination);
                pre.setString(5, departureTime);
                pre.setString(6, arrivalTime);
                pre.setString(7, price);

                int rowsAffected = pre.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Flight details added successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add flight details.");
                }
            }
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "JDBC Driver not found: " + ex.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "SQL Exception: " + ex.getMessage());
            }
        } else if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    private void clearLabels() {
        airlineDataLabel.setText("");
        originDataLabel.setText("");
        destinationDataLabel.setText("");
        departureTimeDataLabel.setText("");
        arrivalTimeDataLabel.setText("");
        priceDataLabel.setText("");
    }


    private void clearFields() {
        airlineField.setText("");
        originField.setText("");
        destinationField.setText("");
        departureTimeField.setText("");
        arrivalTimeField.setText("");
        priceField.setText("");
        autoID();
    }

    public void autoID() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("select MAX(flightid) from intFlights");
            rs.next();
            rs.getString("MAX(flightid)");
            if (rs.getString("MAX(flightid)") == null) {
                flightidLabel.setText("FI001");
            } else {
                long id = Long.parseLong(rs.getString("MAX(flightid)").substring(2, rs.getString("MAX(flightid)").length()));
                id++;
                flightidLabel.setText("FI" + String.format("%03d", id));
            }
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

}
class Domestic extends JFrame implements ActionListener {
    JTextField airlineField, originField, destinationField, departureTimeField, arrivalTimeField, priceField;
    JButton submitButton, clearButton;
    ImageIcon title;
    Connection con;
    Statement stm;
    PreparedStatement pre;
     JTextField flightIdField;
    JLabel airlineLabel, originLabel, destinationLabel, departureTimeLabel, arrivalTimeLabel, priceLabel;
    JLabel airlineDataLabel, originDataLabel, destinationDataLabel, departureTimeDataLabel, arrivalTimeDataLabel, priceDataLabel;
    JButton searchButton, removeButton,backButton;
    JLabel flightidLabel;
    
    public Domestic() {
        // Set up the frame
        super("Airline Details Entry");
        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // Set layout to null for absolute positioning
        setResizable(false);
        setBackground(Color.BLACK);

        title=new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());

       
        JLabel titJLabel=new JLabel("Domestic Flights");
        titJLabel.setForeground(Color.BLACK);
        titJLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        titJLabel.setBounds(300, 10, 300, 100);

        // Create labels and text fields
        JLabel fLabel = new JLabel("Flight ID:");
        fLabel.setBounds(20,150, 100, 30);
        fLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));

        JLabel addf=new JLabel("Add Flight");
        addf.setBounds(20, 100, 200, 50);
        addf.setFont(new Font("Times New Roman",Font.BOLD,30));
        addf.setForeground(Color.BLACK);

        JLabel removef=new JLabel("Remove Flight");
        removef.setBounds(440, 100, 200, 50);
        removef.setFont(new Font("Times New Roman",Font.BOLD,30));
        removef.setForeground(Color.BLACK);

        JLabel sepreation=new JLabel();
        sepreation.setBackground(Color.BLACK);  
        sepreation.setBounds(410, 100, 2, 550);
        sepreation.setOpaque(true);

        flightidLabel = new JLabel();
        flightidLabel.setBounds(230, 150, 150, 40);
        flightidLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        flightidLabel.setForeground(Color.red);
        autoID();

        JLabel airLabel = new JLabel("Airline:");
        airLabel.setBounds(20, 200, 100, 30);
        airLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        airlineField = new JTextField(20);
        airlineField.setBounds(170, 200, 200, 30);
        
        JLabel oriLabel = new JLabel("Origin:");
        oriLabel.setBounds(20, 250, 100, 30);
        oriLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        originField = new JTextField(20);
        originField.setBounds(170, 250, 200, 30);

        JLabel desLabel = new JLabel("Destination:");
        desLabel.setBounds(20, 300, 100, 30);
        desLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        destinationField = new JTextField(20);
        destinationField.setBounds(170, 300, 200, 30);

        JLabel depLabel = new JLabel("Departure Time:");
        depLabel.setBounds(20, 350, 150, 30);
        depLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        departureTimeField = new JTextField(20);
        departureTimeField.setBounds(170, 350, 200, 30);

        JLabel arrLabel = new JLabel("Arrival Time:");
        arrLabel.setBounds(20, 400, 150, 30);
        arrLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        arrivalTimeField = new JTextField(20);
        arrivalTimeField.setBounds(170, 400, 200, 30);

        JLabel pLabel = new JLabel("Price:");
        pLabel.setBounds(20, 450, 100, 30);
        pLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        priceField = new JTextField(20);
        priceField.setBounds(170, 450, 200, 30);

        // Create buttons


        JLabel flightIdInputLabel = new JLabel("Flight ID:");
        flightIdInputLabel.setBounds(480,150, 100, 30);
        flightIdInputLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        flightIdField = new JTextField(20);
        flightIdField.setBounds(580, 150, 200, 30);





        airlineLabel = new JLabel("Airline:");
        airlineLabel.setBounds(480, 200, 100, 30);
        airlineLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        airlineDataLabel = new JLabel();
        airlineDataLabel.setBounds(650, 200, 400, 40);
        airlineDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        airlineDataLabel.setForeground(Color.BLUE);

        originLabel = new JLabel("Origin:");
        originLabel.setBounds(480, 250, 100, 30);
        originLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        originDataLabel = new JLabel();
        originDataLabel.setBounds(650, 250, 400, 40);
        originDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        originDataLabel.setForeground(Color.BLUE);

        destinationLabel = new JLabel("Destination:");
        destinationLabel.setBounds(480, 300, 100, 30);
        destinationLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        destinationDataLabel = new JLabel();
        destinationDataLabel.setBounds(650, 300, 400, 40);
        destinationDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        destinationDataLabel.setForeground(Color.BLUE);

        departureTimeLabel = new JLabel("Departure Time:");
        departureTimeLabel.setBounds(480, 350, 150, 30);
        departureTimeLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        departureTimeDataLabel = new JLabel();
        departureTimeDataLabel.setBounds(650, 350, 400, 40);
        departureTimeDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        departureTimeDataLabel.setForeground(Color.BLUE);

        arrivalTimeLabel = new JLabel("Arrival Time:");
        arrivalTimeLabel.setBounds(480, 400, 150, 30);
        arrivalTimeLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        arrivalTimeDataLabel = new JLabel();
        arrivalTimeDataLabel.setBounds(650, 400, 400, 40);
        arrivalTimeDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        arrivalTimeDataLabel.setForeground(Color.BLUE);

        priceLabel = new JLabel("Price:");
        priceLabel.setBounds(480, 450, 100, 30);
        priceLabel.setFont(new Font("Times New Roman",Font.PLAIN,20));
        priceDataLabel = new JLabel();
        priceDataLabel.setBounds(650, 450, 400, 40);
        priceDataLabel.setFont(new Font("Serif", Font.BOLD, 20));
        priceDataLabel.setForeground(Color.BLUE);

        // Create buttons
        submitButton = new JButton("Submit");
        submitButton.setBounds(270, 500, 100, 30);
        submitButton.addActionListener(this);
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusable(false);


        clearButton = new JButton("Clear");
        clearButton.setBounds(160, 500, 100, 30);
        clearButton.addActionListener(this);
        clearButton.setBackground(Color.BLACK);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusable(false);


        searchButton = new JButton("Search");
        searchButton.setBounds(580, 500, 100, 30);
        searchButton.addActionListener(this);
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusable(false);


        removeButton = new JButton("Remove");
        removeButton.setBounds(680, 500, 100, 30);
        removeButton.addActionListener(this);
        removeButton.setBackground(Color.BLACK);
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusable(false);

        backButton = new JButton("Back");
        backButton.setBounds(20, 500, 70, 30);
        backButton.addActionListener(this);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusable(false);

        // Add components to the frame
        add(titJLabel);
        add(backButton);
        add(fLabel);
        add(addf);
        add(removef);
        add(flightIdInputLabel);
        add(flightIdField);
        add(airlineLabel);
        add(airlineDataLabel);
        add(originLabel);
        add(originDataLabel);
        add(destinationLabel);
        add(destinationDataLabel);
        add(departureTimeLabel);
        add(departureTimeDataLabel);
        add(arrivalTimeLabel);
        add(arrivalTimeDataLabel);
        add(priceLabel);
        add(priceDataLabel);
        add(searchButton);
        add(removeButton);
        add(sepreation);


        // Add components to the frame
        
        add(flightidLabel);
        add(airLabel);
        add(airlineField);
        add(oriLabel);
        add(originField);
        add(desLabel);
        add(destinationField);
        add(depLabel);
        add(departureTimeField);
        add(arrLabel);
        add(arrivalTimeField);
        add(pLabel);
        add(priceField);
        add(submitButton);
        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            String flightId = flightIdField.getText();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                String query = "SELECT * FROM domflights WHERE flightid = ?";
                pre = con.prepareStatement(query);
                pre.setString(1, flightId);
                ResultSet rs = pre.executeQuery();
    
                if (rs.next()) {
                    airlineDataLabel.setText(rs.getString("airline"));
                    originDataLabel.setText(rs.getString("origin"));
                    destinationDataLabel.setText(rs.getString("destination"));
                    departureTimeDataLabel.setText(rs.getString("deptime"));
                    arrivalTimeDataLabel.setText(rs.getString("arrtime"));
                    priceDataLabel.setText(rs.getString("price"));
                } else {
                    JOptionPane.showMessageDialog(this, "Flight not found.");
                    clearLabels();
                }
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }

        else if (e.getSource() == removeButton) {
           
            String flightId = flightIdField.getText();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                String query = "DELETE FROM domflights WHERE flightid = ?";
                pre = con.prepareStatement(query);
                pre.setString(1, flightId);
                int rowsAffected = pre.executeUpdate();
    
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Flight removed successfully.");
                    clearLabels();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to remove flight. Flight ID not found.");
                }
            } catch (ClassNotFoundException | SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
        else if(e.getSource()==backButton){
            new FlightType();
            dispose();
        }
    
        else if (e.getSource() == submitButton) {
            // Handle the submit action
            String flightID = flightidLabel.getText();
            String airline = airlineField.getText();
            String origin = originField.getText();
            String destination = destinationField.getText();
            String departureTime = departureTimeField.getText();
            String arrivalTime = arrivalTimeField.getText();
            String price = priceField.getText();

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                pre = con.prepareStatement("INSERT INTO domflights (flightid, airline, origin, destination, depTime, arrTime, price) VALUES (?, ?, ?, ?, ?, ?, ?)");
                if(flightID.isEmpty()||airline.isEmpty()||origin.isEmpty()||destination.isEmpty()||departureTime.isEmpty()||arrivalTime.isEmpty()||price.isEmpty()){
                    JOptionPane.showMessageDialog(this, "Please enter all details."); 
                }
                else{
                pre.setString(1, flightID);
                pre.setString(2, airline);
                pre.setString(3, origin);
                pre.setString(4, destination);
                pre.setString(5, departureTime);
                pre.setString(6, arrivalTime);
                pre.setString(7, price);

                int rowsAffected = pre.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Flight details added successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add flight details.");
                }
            }
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "JDBC Driver not found: " + ex.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "SQL Exception: " + ex.getMessage());
            }
        } else if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    private void clearLabels() {
        airlineDataLabel.setText("");
        originDataLabel.setText("");
        destinationDataLabel.setText("");
        departureTimeDataLabel.setText("");
        arrivalTimeDataLabel.setText("");
        priceDataLabel.setText("");
    }


    private void clearFields() {
        airlineField.setText("");
        originField.setText("");
        destinationField.setText("");
        departureTimeField.setText("");
        arrivalTimeField.setText("");
        priceField.setText("");
        autoID();
    }

    public void autoID() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            Statement s = con.createStatement();
            ResultSet rs = s.executeQuery("select MAX(flightid) from domflights");
            rs.next();
            rs.getString("MAX(flightid)");
            if (rs.getString("MAX(flightid)") == null) {
                flightidLabel.setText("FD001");
            } else {
                long id = Long.parseLong(rs.getString("MAX(flightid)").substring(2, rs.getString("MAX(flightid)").length()));
                id++;
                flightidLabel.setText("FD" + String.format("%03d", id));
            }
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

}