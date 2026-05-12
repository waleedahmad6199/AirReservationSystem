package ARS;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.*;
import javax.swing.*;
class adminMain extends JFrame implements ActionListener{
    ImageIcon title,side;
    JButton exit,addUser,addFlight,logout;
    JLabel black,image,adminLabel;
    adminMain(){
        
        super("ARS Admin Section");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());

        black=new JLabel();
        black.setBounds(0,0,800,550);
        black.setBackground(Color.black);
        black.setOpaque(true);
        
        side=new ImageIcon(ClassLoader.getSystemResource("Icons/adminMain.jpg"));
        image=new JLabel(side);
        image.setBounds(400,0,400,550);
        image.setOpaque(true);

        adminLabel=new JLabel("Admin Section:");
        adminLabel.setFont(new Font("Times New Roman",Font.BOLD,30));
        adminLabel.setForeground(Color.WHITE);
        adminLabel.setBounds(100, 50, 200, 50);

        addUser=new JButton("Add User");
        addUser.setForeground(Color.BLACK);
        addUser.setBackground(Color.WHITE);
        addUser.setFont(new Font("Times New Roman", Font.BOLD, 20));
        addUser.setBounds(120, 150, 150, 40);
        addUser.addActionListener(this);

        addFlight=new JButton("Add Flight");
        addFlight.setForeground(Color.BLACK);
        addFlight.setBackground(Color.WHITE);
        addFlight.setFont(new Font("Times New Roman", Font.BOLD, 20));
        addFlight.setBounds(120, 250, 150, 40);
        addFlight.addActionListener(this);

        logout=new JButton("Logout");
        logout.setForeground(Color.BLACK);
        logout.setBackground(Color.WHITE);
        logout.setFont(new Font("Times New Roman", Font.BOLD, 20));
        logout.setBounds(120, 450, 150, 40);
        logout.addActionListener(this);

        exit=new JButton("Exit");
        exit.setForeground(Color.BLACK);
        exit.setBackground(Color.WHITE);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 20));
        exit.setBounds(120, 350, 150, 40);
        exit.addActionListener(this);

        add(logout);
        add(addFlight);
        add(exit);
        add(addUser);
        add(adminLabel);
        add(image);
        add(black);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==exit){
            dispose();
        }
        else if(e.getSource()==addUser)
        {
            dispose();
            new adduser();
        }
        else if(e.getSource()==addFlight){
            dispose();
            new FlightType();
        }
        else if(e.getSource()==logout){
            dispose();
            new Selection();
        }
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}

class adduser extends JFrame implements ActionListener {
     
    ImageIcon title,backIcon;
    JButton back,Remove,addb,searchButton;
    JPasswordField passwordField;
    JTextField Username,Email,passportTextField,age;
    JLabel black,addLabel,userJLabel,passJLabel,dobJLabel,emailJLabel,passport,sepreation,removeLabel,admin,cusid,ID;
    JLabel customerIDLabel, usernameLabel, emailLabel, ageLabel, passportLabel, message;
    JTextField customerIDText, usernameText, emailText, ageText, passportText;
  
    Connection con;
    PreparedStatement pre;
    ResultSet rs;

    
    adduser(){
        super("ARS Admin Add/Remove User");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        
        backIcon=new ImageIcon(ClassLoader.getSystemResource("Icons/AdminUser.jpg"));
        black=new JLabel(backIcon);
        black.setBounds(0,0,800,550);
        black.setBackground(new Color(0,0,0,100));
        black.setOpaque(true);

        admin=new JLabel("Admin Section");
        admin.setFont(new Font("Times New Roman", Font.BOLD, 33));
        admin.setForeground(Color.BLACK);
        admin.setBounds(295, 10, 250, 55);


        addLabel=new JLabel("ADD USER:");
        addLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        addLabel.setForeground(Color.BLACK);
        addLabel.setBounds(410, 80, 250, 55);

        removeLabel=new JLabel("REMOVE USER:");
        removeLabel.setFont(new Font("Times New Roman", Font.BOLD, 30));
        removeLabel.setForeground(Color.BLACK);
        removeLabel.setBounds(10, 80, 250, 55);


        cusid=new JLabel("Customer ID:");
            cusid.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            cusid.setForeground(Color.BLACK);
            cusid.setBounds(410,130,150,30);
    
    
            ID=new JLabel();
            ID.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            ID.setForeground(Color.BLUE);
            ID.setBounds(550,130,150,30);
    
            autoID();
    
            userJLabel=new JLabel("Username:");
            userJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            userJLabel.setForeground(Color.BLACK);
            userJLabel.setBounds(430,170,150,30);
    
            passJLabel=new JLabel("Password:");
            passJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            passJLabel.setForeground(Color.BLACK);
            passJLabel.setBounds(430,220,150,30);
    
            emailJLabel=new JLabel("Email:");
            emailJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            emailJLabel.setForeground(Color.BLACK);
            emailJLabel.setBounds(430,270,150,30);
    
            dobJLabel=new JLabel("Age:");
            dobJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            dobJLabel.setForeground(Color.BLACK);
            dobJLabel.setBounds(430,320,150,30);
    
            passport=new JLabel("Passport no:");
            passport.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            passport.setForeground(Color.BLACK);
            passport.setBounds(430,370,150,30);

        Username=new JTextField();
            Username.setBounds(535,175,200,25);
            Username.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            Email=new JTextField();
            Email.setBounds(535,275,200,25);
            Email.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            passwordField=new JPasswordField();
            passwordField.setBounds(535,225,200,25);
    
            passportTextField=new JTextField();
            passportTextField.setBounds(535,375,200,25);
            passportTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            age=new JTextField();
            age.setBounds(535, 325, 30, 25);
            age.setFont(new Font("Times New Roman",Font.BOLD,20));
            age.addKeyListener(new KeyAdapter() {
                @Override
                public void keyTyped(KeyEvent e) {
                    char c = e.getKeyChar();
                    if (!Character.isDigit(c)) {
                        e.consume(); // Ignore this event if it's not a digit
                    }
                }
            });

        
        back=new JButton("Back");
        back.setOpaque(true);
        back.setBounds(30, 450, 70, 30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        back.setFocusable(false);

        Remove=new JButton("Remove");
        Remove.setOpaque(true);
        Remove.setBounds(250, 450, 100, 30);
        Remove.setForeground(Color.WHITE);
        Remove.setBackground(Color.BLACK);
        Remove.addActionListener(this);
        Remove.setFocusable(false);

        addb=new JButton("Add User");
        addb.setOpaque(true);
        addb.setBounds(650, 450, 100, 30);
        addb.setForeground(Color.WHITE);
        addb.setBackground(Color.BLACK);
        addb.addActionListener(this);
        addb.setFocusable(false);

        sepreation= new JLabel();
        sepreation.setBackground(Color.BLACK);  
        sepreation.setBounds(398, 100, 2, 550);
        sepreation.setOpaque(true);

        customerIDLabel = new JLabel("Customer ID:");
        customerIDLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        customerIDLabel.setBounds(10, 140, 150, 30);

        customerIDText = new JTextField();
        customerIDText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        customerIDText.setBounds(150, 140, 150, 30);

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        searchButton.setBounds(270, 180, 100, 30);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBackground(Color.BLACK);
        searchButton.addActionListener(this);
        searchButton.setFocusable(false);

        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        usernameLabel.setBounds(50, 220, 150, 30);

        usernameText = new JTextField();
        usernameText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        usernameText.setBounds(200, 220, 150, 30);
        usernameText.setEditable(false);

        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        emailLabel.setBounds(50, 270, 150, 30);

        emailText = new JTextField();
        emailText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        emailText.setBounds(200, 270, 150, 30);
        emailText.setEditable(false);

        ageLabel = new JLabel("Age:");
        ageLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        ageLabel.setBounds(50, 320, 150, 30);

        ageText = new JTextField();
        ageText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        ageText.setBounds(200, 320, 150, 30);
        ageText.setEditable(false);

        passportLabel = new JLabel("Passport No:");
        passportLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        passportLabel.setBounds(50, 370, 150, 30);

        passportText = new JTextField();
        passportText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        passportText.setBounds(200, 370, 150, 30);
        passportText.setEditable(false);

        message = new JLabel();
        message.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        message.setBounds(30, 385, 700, 30);
        message.setForeground(Color.RED);

        add(customerIDLabel);
        add(customerIDText);
        add(searchButton);
        add(usernameLabel);
        add(usernameText);
        add(emailLabel);
        add(emailText);
        add(ageLabel);
        add(ageText);
        add(passportLabel);
        add(passportText);
        add(message);
        add(cusid);
        add(ID);
        add(admin);
        add(removeLabel);
        add(addb);
        add(Remove);
        add(back);
        add(userJLabel);
        add(sepreation);
        add(black);
        add(age);
        add(Email);
        add(passportTextField);
        add(Username);
        add(passwordField);
        add(userJLabel);
        add(passport);
        add(dobJLabel);
        add(emailJLabel);
        add(passJLabel);
        add(addLabel);
        add(black);
        setLayout(null);
        setVisible(true);
    }

    public void autoID(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                Statement s=con.createStatement();
                ResultSet rs =s.executeQuery("select MAX(ID) from cusignup");
                rs.next();
                rs.getString("MAX(ID)");
                if(rs.getString("MAX(ID)")==null)
                {
                    ID.setText("CS001");
                }
                else{
                    long id=Long.parseLong(rs.getString("MAX(ID)").substring(2,rs.getString("MAX(ID)").length()));
                    id++;
                    ID.setText("CS"+String.format("%03d", id));
                }
        }
        catch(ClassNotFoundException ex){
            ex.printStackTrace();
        }
        catch(SQLException ex){
            ex.printStackTrace();
        }
    }
    public void refreshFrame() {
        Username.setText("");
        passwordField.setText("");
        Email.setText("");
        passportTextField.setText("");
        age.setText("");
        autoID();
        revalidate();
        repaint();
    }
    private void clearFields() {
        customerIDText.setText("");
        usernameText.setText("");
        emailText.setText("");
        ageText.setText("");
        passportText.setText("");
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == back) {
            new adminMain();
            this.dispose();
        }
        if (e.getSource() == addb) {
            String id=ID.getText();
            String username = Username.getText();
            String pass = new String(passwordField.getPassword());
            String passport = passportTextField.getText();
            String email = Email.getText();
            String age = this.age.getText();
            if (username.isEmpty() || pass.isEmpty() || passport.isEmpty() || email.isEmpty() || age.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be completed.");
                return;
            }
    
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                pre = con.prepareStatement("INSERT INTO cusignup (ID, username, password, email, age, passport) VALUES (?, ?, ?, ?, ?, ?)");
                pre.setString(1,id);
                pre.setString(2, username);
                pre.setString(3, pass);
                pre.setString(4, email);
                pre.setString(5, age);
                pre.setString(6, passport);
                 int rowsAffected = pre.executeUpdate();
                if (rowsAffected > 0) {
                     
                    JOptionPane.showMessageDialog(null, "Account Created!");
                    refreshFrame();

                } else {
                   JOptionPane.showMessageDialog(null, "Failed to create account. No rows affected.");
               }
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "JDBC Driver not found: " + ex.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "SQL Exception: " + ex.getMessage());
            }
        }

        //--------------------------------------
        
        String customerID = customerIDText.getText();

        if (customerID.isEmpty()) {
            message.setText("Please enter Customer ID.");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");

            if (e.getSource() == searchButton) {
                pre = con.prepareStatement("SELECT username, email, age, passport FROM cusignup WHERE ID=?");
                pre.setString(1, customerID);
                rs = pre.executeQuery();

                if (rs.next()) {
                    usernameText.setText(rs.getString("username"));
                    emailText.setText(rs.getString("email"));
                    ageText.setText(rs.getString("age"));
                    passportText.setText(rs.getString("passport"));
                    message.setText("");
                } else {
                    message.setText("Customer ID not found.");
                }
            } else if (e.getSource() == Remove) {
                pre = con.prepareStatement("DELETE FROM cusignup WHERE ID=?");
                pre.setString(1, customerID);
                int rowsAffected = pre.executeUpdate();

                if (rowsAffected > 0) {
                    message.setForeground(Color.GREEN);
                    message.setText("Customer removed successfully!");
                    clearFields();
                } else {
                    message.setText("Customer ID not found.");
                }
            } 

        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
            message.setText("JDBC Driver not found.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            message.setText("Database error.");
        }
    
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
 
    }  
      
}
