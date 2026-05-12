package ARS;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.*;
import javax.swing.*;

class LoginFrame extends JFrame implements ActionListener {
    Connection con;
    Statement stm;
    PreparedStatement pre;
    JPanel backPanel, blurPanel;
    JTextField userField;
    JPasswordField passfield;
    JLabel backlLabel, ARS, username, login, pass,quote,credentials,sign,message;
    ImageIcon title, backIcon, logo;
    JButton button,signup,forgot,back;
    ResultSet rs;

    LoginFrame()  {
        super("ARS Login Page");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        setLayout(null);

        backPanel = new JPanel();
        backPanel.setLayout(null);
        backPanel.setBounds(0, 0, 800, 550);
        backIcon = new ImageIcon(ClassLoader.getSystemResource("Icons/fix.jpg"));
        backlLabel = new JLabel(backIcon);
        backlLabel.setBounds(0, 0, 800, 550);
        backPanel.add(backlLabel);

        blurPanel = new JPanel();
        blurPanel.setBounds(50, 120, 390, 320);
        blurPanel.setBackground(new Color(0,0,0, 200));

        ARS = new JLabel();
        ARS.setForeground(Color.BLACK);
        ARS.setText("Air Reservation System");
        ARS.setFont(new Font("Times New Roman", Font.BOLD, 40));
        ARS.setBounds(187, 50, 500, 50);

        login = new JLabel("WELCOME BACK!");
        login.setFont(new Font("Times New Roman", Font.BOLD, 30));
        login.setForeground(Color.YELLOW);

        username = new JLabel("Enter Username:");
        pass = new JLabel("Enter Password:");
        username.setFont(new Font("Times New Roman", Font.BOLD, 19));
        username.setBounds(60, 250, 150, 30);
        username.setForeground(Color.WHITE);

        userField = new JTextField();
        userField.setBounds(215, 250, 200, 30);
        userField.setBackground(Color.DARK_GRAY);
        userField.setForeground(Color.WHITE);
        userField.setFont(new Font("Times New Roman",Font.BOLD,20));


        pass.setFont(new Font("Times New Roman", Font.BOLD, 19));
        pass.setBounds(60, 290, 150, 30);
        pass.setForeground(Color.WHITE);

        passfield = new JPasswordField();
        passfield.setForeground(Color.WHITE);
        passfield.setBounds(215, 290, 200, 30);
        passfield.setBackground(Color.DARK_GRAY);

        button = new JButton("Login");
        button.setBackground(Color.CYAN);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBounds(315, 340, 100, 30);
        button.addActionListener(this);
        button.setFocusable(false);

        quote=new JLabel("Let's Fly Together!");
        quote.setFont(new Font("MV Boli", Font.BOLD, 22));
        quote.setForeground(Color.red);
        quote.setBounds(500, 350, 250, 50);

        credentials=new JLabel("Credentials for Login: ");
        credentials.setFont(new Font("Times New Roman", Font.PLAIN, 26));
        credentials.setForeground(Color.cyan);
        credentials.setBounds(55, 200, 300, 40);

        signup=new JButton("Signup");
        signup.setBounds(250, 400, 100, 20);
        signup.setBackground(new Color(0,0,0,200));
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Arial", Font.PLAIN, 14));
        signup.addActionListener(this);
        signup.setFocusable(false);

        sign=new JLabel("Don't have a account?");
        sign.setFont(new Font("Arial", Font.BOLD, 16));
        sign.setBounds(75,390,200,40);
        sign.setForeground(Color.WHITE);

        forgot=new JButton("Forgot password?");
        forgot.setBackground(Color.BLACK);
        forgot.setForeground(Color.WHITE);
        forgot.setFont(new Font("Times New Roman", Font.BOLD, 16));
        forgot.setBounds(75, 345, 155, 20);
        forgot.addActionListener(this);
        forgot.setFocusable(false);

        back=new JButton("Back");
        back.setOpaque(true);
        back.setBounds(30, 450, 70, 30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        back.setFocusable(false);

        message = new JLabel();
        message.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        message.setBounds(150, 180, 200, 30);
        message.setForeground(Color.RED);

        add(back);
        add(message);
        add(forgot);
        add(sign);
        add(signup);
        add(credentials);
        add(quote);
        add(userField);
        add(username);
        add(pass);
        add(passfield);
        add(button);
        blurPanel.add(login);
        add(ARS);
        add(blurPanel);
        add(backPanel);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button){
            String adid=userField.getText();
            String passString=new String(passfield.getPassword());
            if (adid.isEmpty() || passString.isEmpty()) {
                message.setText("Please enter all fields.");
                return;
            }

         try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            pre = con.prepareStatement("SELECT * FROM cusignup WHERE username=? AND password=?");
             pre.setString(1, adid);
                pre.setString(2, passString);
                rs = pre.executeQuery();

                if (rs.next()) {
                    message.setText("Login successful!");
                    new Dashboard();
                    this.dispose();
                    
                }
                else {
                message.setText("Invalid username or password.");
                 }
            }
     catch (ClassNotFoundException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "JDBC Driver not found: " + ex.getMessage());
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "SQL Exception: " + ex.getMessage());
    }
}
        

        else if(e.getSource()==signup){
            dispose();
            new SignupFrame();

        }
        else if(e.getSource()==back){
            dispose();
            new Selection();
        }
        else if(e.getSource()==forgot){
            dispose();
            new cForgot();
        }
        

        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
class SignupFrame extends JFrame implements ActionListener{
    ImageIcon title,side;
    JLayeredPane pane;
    JButton Signup,Login,back;
    JPasswordField passwordField;
    JTextField Username,Email,passportTextField,age;
    JLabel black,image,signLabel,userJLabel,passJLabel,dobJLabel,emailJLabel,alreadyJLabel,passport,quote1,quote2,cusid,ID;
    Connection con;
    Statement stm;
    PreparedStatement pre;
    SignupFrame(){     
            super("ARS Signup Page");
            setSize(800, 550);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setResizable(false);
            title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
            setIconImage(title.getImage());
            pane=new JLayeredPane();
            pane.setBounds(0,0,800,550);
            black=new JLabel();
            pane.setLayout(null);
            black.setBounds(0,0,800,550);
            black.setBackground(Color.WHITE);
            black.setOpaque(true);
    
            
            
            side=new ImageIcon(ClassLoader.getSystemResource("Icons/signup.jpg"));
            image=new JLabel(side);
            image.setBounds(-10,0,400,550);
            image.setOpaque(true);
    
            signLabel=new JLabel("SignUp:");
            signLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
            signLabel.setForeground(Color.BLACK);
            signLabel.setBounds(410, 15, 150, 55);
    
            cusid=new JLabel("Customer ID:");
            cusid.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            cusid.setForeground(Color.BLACK);
            cusid.setBounds(410,90,150,30);
    
    
            ID=new JLabel();
            ID.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            ID.setForeground(Color.BLUE);
            ID.setBounds(550,90,150,30);
    
            autoID();
    
            userJLabel=new JLabel("Username:");
            userJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            userJLabel.setForeground(Color.BLACK);
            userJLabel.setBounds(430,140,150,30);
    
            passJLabel=new JLabel("Password:");
            passJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            passJLabel.setForeground(Color.BLACK);
            passJLabel.setBounds(430,190,150,30);
    
            emailJLabel=new JLabel("Email:");
            emailJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            emailJLabel.setForeground(Color.BLACK);
            emailJLabel.setBounds(430,240,150,30);
    
            dobJLabel=new JLabel("Age:");
            dobJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            dobJLabel.setForeground(Color.BLACK);
            dobJLabel.setBounds(430,290,150,30);
    
            passport=new JLabel("Passport no:");
            passport.setFont(new Font("Times New Roman", Font.PLAIN, 20));
            passport.setForeground(Color.BLACK);
            passport.setBounds(430,340,150,30);
    
            alreadyJLabel=new JLabel("Already have a account?");
            alreadyJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 17));
            alreadyJLabel.setForeground(Color.BLACK);
            alreadyJLabel.setBounds(460,400,200,30);
    
            Signup=new JButton("Signup");
            Signup.setFont(new Font("Times New Roman", Font.BOLD, 16));
            Signup.setForeground(Color.BLACK);
            Signup.setBackground(Color.CYAN);
            Signup.setBounds(650,450,100,30);
            Signup.setFocusable(false);
            Signup.addActionListener(this);
            Signup.setFocusable(false);
    
            Login=new JButton("Login");
            Login.setFont(new Font("Times New Roman", Font.BOLD, 14));
            Login.setForeground(Color.BLACK);
            Login.setBackground(Color.white);
            Login.setBounds(630,405,100,20);
            Login.addActionListener(this);
            Login.setFocusable(false);
            Login.setFocusable(false);
    
            Username=new JTextField();
            Username.setBounds(535,145,200,25);
            Username.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            Email=new JTextField();
            Email.setBounds(535,245,200,25);
            Email.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            passwordField=new JPasswordField();
            passwordField.setBounds(535,195,200,25);
    
            passportTextField=new JTextField();
            passportTextField.setBounds(535,345,200,25);
            passportTextField.setFont(new Font("Times New Roman",Font.BOLD,20));
    
            age=new JTextField();
            age.setBounds(535, 295, 30, 25);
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
    
            quote1=new JLabel("\"The sky is not the limit, it's just the beginning\"");
            quote1.setFont(new Font("Times New Roman", Font.BOLD, 18));
            quote1.setForeground(Color.BLACK);
            quote1.setBounds(5, 225, 400, 35);
    
            quote2=new JLabel("Let's Fly Together!");
            quote2.setFont(new Font("MV Boli", Font.BOLD, 22));
            quote2.setForeground(Color.red);
            quote2.setBounds(75, 350, 250, 50);
    
            back=new JButton("Back");
            back.setOpaque(true);
            back.setBounds(430, 450, 70, 30);
            back.setForeground(Color.BLACK);
            back.setBackground(Color.WHITE);
            back.addActionListener(this);
            back.setFocusable(false);
            back.setFocusable(false);
    
            pane.add(cusid);
            pane.add(ID);
            pane.add(quote1);
            pane.add(back);
            pane.add(quote2);
            pane.add(age);
            pane.add(Email);
            pane.add(passportTextField);
            pane.add(Username);
            pane.add(passwordField);
            pane.add(Login);
            pane.add(Signup);
            pane.add(alreadyJLabel);
            pane.add(userJLabel);
            pane.add(passport);
            pane.add(dobJLabel);
            pane.add(emailJLabel);
            pane.add(passJLabel);
            pane.add(signLabel);
            pane.add(image);
            pane.add(black);
            add(pane);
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
        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == Signup) {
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
                        refreshFrame(); 
                        JOptionPane.showMessageDialog(null, "Account Created!");
    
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
        
    
            
            else if(e.getSource()==back){
                dispose();
                new Selection();
            }
            else if (e.getSource()==Login){
                dispose();
                new LoginFrame();
            }
           
            throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
        }
    }
class Selection extends JFrame implements ActionListener{
    ImageIcon title,backIcon;
    JLayeredPane pane;
    JLabel text,background,acctype;
    JButton Admin,consumer;

    Selection(){
        super("ARS Selection Page"); 
        setSize(450,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
   
        pane=new JLayeredPane();
        pane.setBounds(0,0,450,250);
        pane.setLayout(null);

        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        text =new JLabel("Select the account type!");
        backIcon=new ImageIcon(ClassLoader.getSystemResource("Icons/selection.jpeg"));

        background=new JLabel(backIcon);
        background.setBounds(0,0,450,250);
        background.setOpaque(true);

        acctype=new JLabel("Select the account type!");
        acctype.setFont(new Font("Times New Roman", Font.BOLD, 20));
        acctype.setBounds(110,40,250,30);
        acctype.setForeground(Color.WHITE);

        Admin=new JButton("Admin");
        Admin.setBackground(new Color(0,0,0));
        Admin.setForeground(Color.WHITE);
        Admin.setBounds(40,120,100,30);
        Admin.addActionListener(this);
        Admin.setFocusable(false);

        consumer=new JButton("Consumer");
        consumer.setBackground(new Color(0,0,0));
        consumer.setForeground(Color.WHITE);
        consumer.setBounds(300,120,100,30);
        consumer.addActionListener(this);
        consumer.setFocusable(false);

        pane.add(consumer);
        pane.add(Admin);
        pane.add(acctype);
        pane.add(background);
        add(pane);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==consumer){
            dispose();
            new LoginFrame();
        }
        if(e.getSource()==Admin){
            dispose();
            new adminLogin();
        }

        //throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
class adminSignup extends JFrame implements ActionListener{
    ImageIcon title,side;
    JLayeredPane pane;
    JButton Signup,Login,back;
    JPasswordField passwordField,keycode;
    JTextField Username,Email,age;
    JLabel black,image,signLabel,userJLabel,passJLabel,dobJLabel,emailJLabel,alreadyJLabel,admid,ID,Key,msg;
    Connection con;
    Statement stm;
    PreparedStatement pre;
    adminSignup(){
    super("ARS Admin Signup Page");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        pane=new JLayeredPane();
        pane.setBounds(0,0,800,550);
        black=new JLabel();
        pane.setLayout(null);
        black.setBounds(0,0,800,550);
        black.setBackground(Color.WHITE);
        black.setOpaque(true);
        
        side=new ImageIcon(ClassLoader.getSystemResource("Icons/signup.jpg"));
        image=new JLabel(side);
        image.setBounds(-10,0,400,550);
        image.setOpaque(true);

        signLabel=new JLabel("Admin SignUp:");
        signLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
        signLabel.setForeground(Color.BLACK);
        signLabel.setBounds(420, 15, 250, 55);

        admid=new JLabel("Admin ID:");
        admid.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        admid.setForeground(Color.BLACK);
        admid.setBounds(430,90,150,30);

        ID=new JLabel();
        ID.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        ID.setForeground(Color.red);
        ID.setBounds(550,90,150,30);
        this.autoID();

        userJLabel=new JLabel("Name:");
        userJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        userJLabel.setForeground(Color.BLACK);
        userJLabel.setBounds(430,140,150,30);

        passJLabel=new JLabel("Password:");
        passJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        passJLabel.setForeground(Color.BLACK);
        passJLabel.setBounds(430,190,150,30);

        emailJLabel=new JLabel("Email:");
        emailJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        emailJLabel.setForeground(Color.BLACK);
        emailJLabel.setBounds(430,240,150,30);
    
        dobJLabel=new JLabel("Age:");
        dobJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        dobJLabel.setForeground(Color.BLACK);
        dobJLabel.setBounds(430,290,150,30);

        alreadyJLabel=new JLabel("Already have a account?");
        alreadyJLabel.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        alreadyJLabel.setForeground(Color.BLACK);
        alreadyJLabel.setBounds(460,400,200,30);

        Signup=new JButton("Signup");
        Signup.setFont(new Font("Times New Roman", Font.BOLD, 16));
        Signup.setForeground(Color.BLACK);
        Signup.setBackground(Color.CYAN);
        Signup.setBounds(650,450,100,30);
        Signup.setFocusable(false);
        Signup.addActionListener(this);
        Signup.setFocusable(false);

        Login=new JButton("Login");
        Login.setFont(new Font("Times New Roman", Font.BOLD, 14));
        Login.setForeground(Color.BLACK);
        Login.setBackground(Color.white);
        Login.setBounds(630,405,100,20);
        Login.addActionListener(this);
        Login.setFocusable(false);

        Username=new JTextField();
        Username.setBounds(535,145,200,25);
        Username.setFont(new Font("Times New Roman",Font.BOLD,20));
    
        Email=new JTextField();
        Email.setBounds(535,245,200,25);
        Email.setFont(new Font("Times New Roman",Font.BOLD,20));

        passwordField=new JPasswordField();
        passwordField.setBounds(535,195,200,25);

        age=new JTextField();
        age.setBounds(535, 295, 30, 25);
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

        Key=new JLabel("Admin Keycode:");
        Key.setBounds(415, 340, 200, 30);
        Key.setForeground(Color.BLACK);
        Key.setFont(new Font("Times New Roman",Font.PLAIN,20));

        keycode=new JPasswordField();
        keycode.setBounds(555, 340, 200,25);
        keycode.setForeground(Color.BLACK);
        keycode.setBackground(Color.WHITE);
        keycode.setFont(new Font("Times New Roman",Font.PLAIN,20));
        keycode.addKeyListener(new KeyAdapter() {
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
        back.setBounds(430, 450, 70, 30);
        back.setForeground(Color.BLACK);
        back.setBackground(Color.WHITE);
        back.addActionListener(this);
        back.setFocusable(false);

        msg=new JLabel();
        msg.setBounds(460, 370, 150, 30);
        msg.setForeground(Color.RED);
        msg.setFont(new Font("Times New Roman", Font.BOLD, 14));
     
        pane.add(msg);
        pane.add(keycode);
        pane.add(Key);
        pane.add(back);
        pane.add(age);
        pane.add(Email);
        pane.add(Username);
        pane.add(passwordField);
        pane.add(Login);
        pane.add(Signup);
        pane.add(alreadyJLabel);
        pane.add(userJLabel);
        pane.add(admid);
        pane.add(ID);
        pane.add(dobJLabel);
        pane.add(emailJLabel);
        pane.add(passJLabel);
        pane.add(signLabel);
        pane.add(image);
        pane.add(black);
        add(pane);
        setLayout(null);
        setVisible(true);

}
public void autoID(){
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            Statement s=con.createStatement();
            ResultSet rs =s.executeQuery("select MAX(ID) from admsignup");
            rs.next();
            rs.getString("MAX(ID)");
            if(rs.getString("MAX(ID)")==null)
            {
                ID.setText("AD001");
            }
            else{
                long id=Long.parseLong(rs.getString("MAX(ID)").substring(2,rs.getString("MAX(ID)").length()));
                id++;
                ID.setText("AD"+String.format("%03d", id));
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
    age.setText("");
    autoID();
    revalidate();
    repaint();
}

@Override
public void actionPerformed(ActionEvent e) {
    if(e.getSource()==Signup){
        String id=ID.getText();
        String username = Username.getText();
        String pass = new String(passwordField.getPassword());
        String email = Email.getText();
        String age = this.age.getText();
        String code= new String(keycode.getPassword());
        double doubleCode;
        double special=47632;

        try {
        doubleCode = Double.parseDouble(code);
        } catch (NumberFormatException d) {
            System.out.println("Invalid input, unable to convert to double.");
            doubleCode = 0.0; // or handle the error as needed
}

            if (username.isEmpty() || pass.isEmpty() || email.isEmpty() || age.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be completed.");
                return;
            }
            if(doubleCode==special){
        
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
                    pre = con.prepareStatement("INSERT INTO admsignup (ID, name, password, email, age ) VALUES (?, ?, ?, ?, ?)");
                    pre.setString(1,id);
                    pre.setString(2, username);
                    pre.setString(3, pass);
                    pre.setString(4, email);
                    pre.setString(5, age);
                     int rowsAffected = pre.executeUpdate();
                    if (rowsAffected > 0) {
                        refreshFrame(); 
                        JOptionPane.showMessageDialog(null, "Account Created!");
                        new adminLogin();
                        this.dispose();
    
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
            else{
                msg.setText("Invalid Keycode");
            }
         
        }
        
    
    
    else if (e.getSource()==Login){
        dispose();
        new adminLogin();
    }
    else if(e.getSource()==back){
        dispose();
        new Selection();
    }
    
    //throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
}

}
class adminLogin extends JFrame implements ActionListener {

    Connection con;
    Statement stm;
    PreparedStatement pre;
    JPanel backPanel, blurPanel;
    JTextField userField;
    JPasswordField passfield;
    JLabel backlLabel, ARS, username, login, pass,quote,credentials,sign,message;
    ImageIcon title, backIcon, logo;
    JButton button,signup,forgot,back;
    ResultSet rs;

    adminLogin() {
        super("ARS Admin Login Page");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        setLayout(null);

        backPanel = new JPanel();
        backPanel.setLayout(null);
        backPanel.setBounds(0, 0, 800, 550);
        backIcon = new ImageIcon(ClassLoader.getSystemResource("Icons/new.jpg"));
        backlLabel = new JLabel(backIcon);
        backlLabel.setBounds(0, 0, 800, 550);
        backPanel.add(backlLabel);

        blurPanel = new JPanel();
        blurPanel.setBounds(50, 120, 390, 320);
        blurPanel.setBackground(new Color(0,0,0, 200));

        ARS = new JLabel();
        ARS.setForeground(Color.WHITE);
        ARS.setText("Air Reservation System");
        ARS.setFont(new Font("Times New Roman", Font.BOLD, 40));
        ARS.setBounds(187, 50, 500, 50);

        login = new JLabel("Admin Login");
        login.setFont(new Font("Times New Roman", Font.BOLD, 30));
        login.setForeground(Color.YELLOW);

        username = new JLabel("Enter Admin ID:");
        pass = new JLabel("Enter Password:");
        username.setFont(new Font("Times New Roman", Font.BOLD, 19));
        username.setBounds(60, 250, 150, 30);
        username.setForeground(Color.WHITE);

        userField = new JTextField();
        userField.setBounds(215, 250, 200, 30);
        userField.setBackground(Color.DARK_GRAY);
        userField.setForeground(Color.WHITE);
        userField.setFont(new Font("Times New Roman",Font.BOLD,20));

        pass.setFont(new Font("Times New Roman", Font.BOLD, 19));
        pass.setBounds(60, 290, 150, 30);
        pass.setForeground(Color.WHITE);

        passfield = new JPasswordField();
        passfield.setForeground(Color.WHITE);
        passfield.setBounds(215, 290, 200, 30);
        passfield.setBackground(Color.DARK_GRAY);

        button = new JButton("Login");
        button.setBackground(Color.CYAN);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBounds(315, 340, 100, 30);
        button.addActionListener(this);
        button.setFocusable(false);

        quote=new JLabel("Let's Fly Together!");
        quote.setFont(new Font("MV Boli", Font.BOLD, 22));
        quote.setForeground(Color.red);
        quote.setBounds(500, 350, 250, 50);

        credentials=new JLabel("Credentials for Login: ");
        credentials.setFont(new Font("Times New Roman", Font.PLAIN, 26));
        credentials.setForeground(Color.cyan);
        credentials.setBounds(55, 200, 300, 40);

        signup=new JButton("Signup");
        signup.setBounds(250, 400, 100, 20);
        signup.setBackground(new Color(0,0,0,200));
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Arial", Font.PLAIN, 14));
        signup.addActionListener(this);
        signup.setFocusable(false);

        sign=new JLabel("Create a admin account");
        sign.setFont(new Font("Arial", Font.BOLD, 16));
        sign.setBounds(65,390,200,40);
        sign.setForeground(Color.WHITE);

        forgot=new JButton("Forgot password?");
        forgot.setBackground(Color.BLACK);
        forgot.setForeground(Color.WHITE);
        forgot.setFont(new Font("Times New Roman", Font.BOLD, 16));
        forgot.setBounds(75, 345, 155, 20);
        forgot.addActionListener(this);
        forgot.setFocusable(false);

        back=new JButton("Back");
        back.setOpaque(true);
        back.setBounds(30, 450, 70, 30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        back.addActionListener(this);
        back.setFocusable(false);

        message = new JLabel();
        message.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        message.setBounds(155, 170, 200, 40);
        message.setForeground(Color.RED);

        add(back);
        add(message);
        add(forgot);
        add(sign);
        add(signup);
        add(credentials);
        add(quote);
        add(userField);
        add(username);
        add(pass);
        add(passfield);
        add(button);
        blurPanel.add(login);
        add(ARS);
        add(blurPanel);
        add(backPanel);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==button){
            String adid=userField.getText();
            String passString=new String(passfield.getPassword());
            if (adid.isEmpty() || passString.isEmpty()) {
                message.setText("Please enter all fields.");
                return;
            }

         try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            pre = con.prepareStatement("SELECT * FROM admsignup WHERE ID=? AND password=?");
             pre.setString(1, adid);
                pre.setString(2, passString);
                rs = pre.executeQuery();

                if (rs.next()) {
                    message.setText("Login successful!");
                    new adminMain();
                    this.dispose();
                }
                else {
                message.setText("Invalid ID or password.");
                 }
            }
     catch (ClassNotFoundException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "JDBC Driver not found: " + ex.getMessage());
    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "SQL Exception: " + ex.getMessage());
    }
}
        

        else if(e.getSource()==signup){
            dispose();
            new adminSignup();

        }
        else if(e.getSource()==back){
            dispose();
            new Selection();
        }
        else if (e.getSource()==forgot){
            dispose();
            new AForgot();
        }
        
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}


class cForgot extends JFrame implements ActionListener {

    private JTextField customerIdField;
    private JLabel nameLabel, customerNameLabel, newPasswordLabel, confirmPasswordLabel;
    private JPasswordField newPasswordField, confirmPasswordField;
    private JButton submitButton, changePasswordButton;
    private Connection con;
    ImageIcon title;
    JButton backButton;

    public cForgot() {
        setTitle("ARS Customer Forgot Password");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);  // Use null layout for absolute positioning

        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());

        JLabel customerIdLabel = new JLabel("Customer ID:");
        customerIdLabel.setBounds(50, 30, 100, 25);
        add(customerIdLabel);

        customerIdField = new JTextField(15);
        customerIdField.setBounds(160, 30, 150, 25);
        add(customerIdField);

        submitButton = new JButton("Submit");
        submitButton.setBounds(160, 60, 100, 25);
        submitButton.addActionListener(this);
        submitButton.setFocusable(false);
        add(submitButton);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 100, 25);
        nameLabel.setVisible(false);
        add(nameLabel);

        customerNameLabel = new JLabel();
        customerNameLabel.setBounds(160, 100, 150, 25);
        customerNameLabel.setVisible(false);
        add(customerNameLabel);

        newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setBounds(50, 130, 100, 25);
        newPasswordLabel.setVisible(false);
        add(newPasswordLabel);

        newPasswordField = new JPasswordField(15);
        newPasswordField.setBounds(160, 130, 150, 25);
        newPasswordField.setVisible(false);
        add(newPasswordField);

        confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(50, 160, 120, 25);
        confirmPasswordLabel.setVisible(false);
        add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField(15);
        confirmPasswordField.setBounds(160, 160, 150, 25);
        confirmPasswordField.setVisible(false);
        add(confirmPasswordField);

        backButton = new JButton("Back");
        backButton.setBounds(10, 270, 70, 25);
        backButton.addActionListener(this);
        backButton.setFocusable(false);
        add(backButton);

        changePasswordButton = new JButton("Change Password");
        changePasswordButton.setBounds(160, 190, 150, 25);
        changePasswordButton.addActionListener(this);
        changePasswordButton.setVisible(false);
        changePasswordButton.setFocusable(false);
        add(changePasswordButton);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String customerId = customerIdField.getText().trim();
            if (!customerId.isEmpty()) {
                loadCustomerData(customerId);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter your Customer ID");
            }
        } else if (e.getSource() == changePasswordButton) {
            String newPassword = new String(newPasswordField.getPassword()).trim();
            String confirmPassword = new String(confirmPasswordField.getPassword()).trim();
            if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all password fields");
            } else if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match");
            } else {
                changePassword(customerIdField.getText().trim(), newPassword);
            }
        }
        else if (e.getSource() == backButton) {
            new adminLogin();
            dispose(); // Close the current frame
        }
    }
    private void loadCustomerData(String customerId) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            String query = "SELECT username FROM cusignup WHERE ID = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, customerId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String customerName = rs.getString("username");
                nameLabel.setVisible(true);
                customerNameLabel.setText(customerName);
                customerNameLabel.setVisible(true);
                newPasswordLabel.setVisible(true);
                newPasswordField.setVisible(true);
                confirmPasswordLabel.setVisible(true);
                confirmPasswordField.setVisible(true);
                changePasswordButton.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Customer ID not found");
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    private void changePassword(String customerId, String newPassword) {
        try {
            String query = "UPDATE cusignup SET password = ? WHERE ID = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, newPassword);
            pstmt.setString(2, customerId);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Password changed successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to change password");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }
}
class AForgot extends JFrame implements ActionListener {
    private JTextField adminIDField, adminPinField, newPasswordField;
    private JLabel adminIDLabel, adminPinLabel, nameLabel, newPasswordLabel;
    private JButton submitButton, changePasswordButton, backButton;
    private String adminName;

    private static final String ADMIN_PIN = "47632";
    private Connection con;

    public AForgot() {
        setTitle("Admin Forgot Password");
        setSize(400, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        adminIDLabel = new JLabel("Admin ID:");
        adminIDLabel.setBounds(50, 30, 100, 25);
        add(adminIDLabel);

        adminIDField = new JTextField();
        adminIDField.setBounds(150, 30, 150, 25);
        add(adminIDField);

        adminPinLabel = new JLabel("Admin Pin:");
        adminPinLabel.setBounds(50, 70, 100, 25);
        add(adminPinLabel);

        adminPinField = new JTextField();
        adminPinField.setBounds(150, 70, 150, 25);
        add(adminPinField);

        submitButton = new JButton("Submit");
        submitButton.setBounds(150, 110, 150, 25);
        submitButton.addActionListener(this);
        submitButton.setFocusable(false);
        add(submitButton);

        nameLabel = new JLabel("Admin Name:");
        nameLabel.setBounds(50, 150, 250, 25);
        add(nameLabel);

        newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setBounds(50, 190, 100, 25);
        add(newPasswordLabel);

        newPasswordField = new JTextField();
        newPasswordField.setBounds(150, 190, 150, 25);
        newPasswordField.setEnabled(false);
        add(newPasswordField);

        changePasswordButton = new JButton("Change Password");
        changePasswordButton.setBounds(150, 230, 150, 25);
        changePasswordButton.addActionListener(this);
        changePasswordButton.setEnabled(false);
        changePasswordButton.setFocusable(false);
        add(changePasswordButton);

        backButton = new JButton("Back");
        backButton.setBounds(10, 270, 70, 25);
        backButton.addActionListener(this);
        backButton.setFocusable(false);
        add(backButton);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String adminID = adminIDField.getText();
            String adminPin = adminPinField.getText();

            if (adminPin.equals(ADMIN_PIN)) {
                fetchAdminName(adminID);
                if (adminName != null) {
                    nameLabel.setText("Admin Name: " + adminName);
                    newPasswordField.setEnabled(true);
                    changePasswordButton.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin ID");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Pin");
            }
        }

        if (e.getSource() == changePasswordButton) {
            String newPassword = newPasswordField.getText();
            if(newPassword.isEmpty()){
                JOptionPane.showMessageDialog(this, "Empty password feild");

            }
            else{
            changePassword(newPassword);
            new adminLogin();
            dispose();
            }
           // new loginFrame();
        }

        if (e.getSource() == backButton) {
            new adminLogin();
            dispose(); // Close the current frame
        }
    }
    private void fetchAdminName(String adminID) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
            String query = "SELECT name FROM admsignup WHERE ID = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, adminID);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                adminName = rs.getString("name");
            } else {
                adminName = null;
            }

            rs.close();
            pstmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching admin name: " + ex.getMessage());
        }
    }
    private void changePassword(String newPassword) {
        try {
            String adminID = adminIDField.getText();
            String query = "UPDATE admsignup SET password = ? WHERE ID = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, newPassword);
            pstmt.setString(2, adminID);
            int updated = pstmt.executeUpdate();

            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Password updated successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update password");
            }

            pstmt.close();
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating password: " + ex.getMessage());
        }
    }
}