package ARS;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.*;

class AccountManagementFrame extends JFrame implements ActionListener {
    ImageIcon title,back;
    JLabel customerIDLabel, oldUsernameLabel, newUsernameLabel, oldPasswordLabel, newPasswordLabel, confirmPasswordLabel, message,backJLabel,mainJLabel;
    JTextField customerIDText, oldUsernameText, newUsernameText;
    JPasswordField oldPasswordText, newPasswordText, confirmPasswordText;
    JButton searchButton, changeUsernameButton, changePasswordButton, backButton;
    Connection con;
    PreparedStatement pre;
    ResultSet rs;

    AccountManagementFrame() {
        super("Account Management");
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        back=new ImageIcon(ClassLoader.getSystemResource("Icons/account back.jpg"));
        backJLabel=new JLabel(back);
        backJLabel.setBounds(0,0,800,550);

        customerIDLabel = new JLabel("Customer ID:");
        customerIDLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        customerIDLabel.setForeground(Color.BLACK);
        customerIDLabel.setBounds(50, 150, 150, 30);

        mainJLabel=new JLabel("Account Center");
        mainJLabel.setFont(new Font("Times New Roman",Font.BOLD,40));
        mainJLabel.setForeground(Color.WHITE);
        mainJLabel.setBounds(300, 20, 1000, 60);

        customerIDText = new JTextField();
        customerIDText.setFont(new Font("Times New Roman", Font.BOLD, 20));
        customerIDText.setBounds(200, 150, 150, 30);

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        searchButton.setBounds(370, 150, 100, 30);
        searchButton.addActionListener(this);

        oldUsernameLabel = new JLabel("Current Username:");
        oldUsernameLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        oldUsernameLabel.setBounds(50, 200, 200, 30);
        oldUsernameLabel.setForeground(Color.BLACK);

        oldUsernameText = new JTextField();
        oldUsernameText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        oldUsernameText.setBounds(200, 200, 150, 30);
        oldUsernameText.setEditable(false);

        // Change Username Section
        newUsernameLabel = new JLabel("New Username:");
        newUsernameLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        newUsernameLabel.setForeground(Color.BLACK);
        newUsernameLabel.setBounds(50, 250, 150, 30);

        newUsernameText = new JTextField();
        newUsernameText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        newUsernameText.setBounds(200, 250, 150, 30);

        changeUsernameButton = new JButton("Change Username");
        changeUsernameButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        changeUsernameButton.setBounds(200, 350, 170, 30);
        changeUsernameButton.setBackground(Color.WHITE);
        changeUsernameButton.setForeground(Color.BLACK);
        changeUsernameButton.addActionListener(this);

        // Change Password Section
        oldPasswordLabel = new JLabel("Old Password:");
        oldPasswordLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        oldPasswordLabel.setBounds(400, 200, 150, 30);
        oldPasswordLabel.setForeground(Color.WHITE);

        oldPasswordText = new JPasswordField();
        oldPasswordText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        oldPasswordText.setBounds(550, 200, 150, 30);

        newPasswordLabel = new JLabel("New Password:");
        newPasswordLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        newPasswordLabel.setBounds(400, 250, 150, 30);
        newPasswordLabel.setForeground(Color.WHITE);

        newPasswordText = new JPasswordField();
        newPasswordText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        newPasswordText.setBounds(550, 250, 150, 30);

        confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        confirmPasswordLabel.setBounds(400, 300, 150, 30);
        confirmPasswordLabel.setForeground(Color.WHITE);

        confirmPasswordText = new JPasswordField();
        confirmPasswordText.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        confirmPasswordText.setBounds(550, 300, 150, 30);

        changePasswordButton = new JButton("Change Password");
        changePasswordButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        changePasswordButton.setBounds(550, 350, 170, 30);
        changePasswordButton.setBackground(Color.WHITE);
        changePasswordButton.setForeground(Color.BLACK);
        changePasswordButton.addActionListener(this);

        backButton = new JButton("Back");
        backButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        backButton.setBounds(50, 450, 100, 30);
        backButton.addActionListener(this);

        message = new JLabel();
        message.setFont(new Font("Times New Roman", Font.BOLD, 18));
        message.setBounds(50, 400, 1000, 30);
        message.setForeground(Color.RED);
        
       add(mainJLabel);
        add(customerIDLabel);
        add(customerIDText);
        add(searchButton);
        add(oldUsernameLabel);
        add(oldUsernameText);
        add(newUsernameLabel);
        add(newUsernameText);
        add(changeUsernameButton);
        add(oldPasswordLabel);
        add(oldPasswordText);
        add(newPasswordLabel);
        add(newPasswordText);
        add(confirmPasswordLabel);
        add(confirmPasswordText);
        add(changePasswordButton);
        add(backButton);
        add(message);
        add(backJLabel);
        

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        String customerID = customerIDText.getText();


        

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ars", "root", "");
             if (e.getSource() == backButton) {
                dispose();
                new Dashboard();
                
            }


            else if (e.getSource() == searchButton) {
                if (customerID.isEmpty()) {
                    message.setText("Please enter Customer ID.");
                    return;
                }
                pre = con.prepareStatement("SELECT username FROM cusignup WHERE ID=?");
                pre.setString(1, customerID);
                rs = pre.executeQuery();

                if (rs.next()) {
                    oldUsernameText.setText(rs.getString("username"));
                    message.setText("");
                } else {
                    message.setText("Customer ID not found.");
                }
            } else if (e.getSource() == changeUsernameButton) {
                String newUsername = newUsernameText.getText();

                if (newUsername.isEmpty()) {
                    message.setText("Please enter a new username.");
                    return;
                }

                pre = con.prepareStatement("UPDATE cusignup SET username=? WHERE ID=?");
                pre.setString(1, newUsername);
                pre.setString(2, customerID);
                int rowsAffected = pre.executeUpdate();

                if (rowsAffected > 0) {
                    message.setForeground(Color.GREEN);
                    message.setText("Username changed successfully!");
                    oldUsernameText.setText(newUsername);
                } else {
                    message.setText("Customer ID not found.");
                }

            } else if (e.getSource() == changePasswordButton) {
                String oldPassword = new String(oldPasswordText.getPassword());
                String newPassword = new String(newPasswordText.getPassword());
                String confirmPassword = new String(confirmPasswordText.getPassword());

                if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                    message.setText("Please fill in all password fields.");
                    return;
                }

                if (!newPassword.equals(confirmPassword)) {
                    message.setText("New password and confirmation do not match.");
                    return;
                }

                pre = con.prepareStatement("SELECT password FROM cusignup WHERE ID=?");
                pre.setString(1, customerID);
                rs = pre.executeQuery();

                if (rs.next()) {
                    String existingPassword = rs.getString("password");
                    if (!existingPassword.equals(oldPassword)) {
                        message.setText("Old password is incorrect.");
                    } else {
                        pre = con.prepareStatement("UPDATE cusignup SET password=? WHERE ID=?");
                        pre.setString(1, newPassword);
                        pre.setString(2, customerID);
                        int rowsAffected = pre.executeUpdate();
                        if (rowsAffected > 0) {
                            message.setForeground(Color.GREEN);
                            message.setText("Password changed successfully!");
                        } else {
                            message.setText("Failed to change password. Try again.");
                        }
                    }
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
        
    }
}
