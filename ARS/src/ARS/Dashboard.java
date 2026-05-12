package ARS;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.*;

class Dashboard extends JFrame implements MouseListener{

    JButton BookingButton, FlightButton, AccountButton, CalenderButton, ExitButton, FeedBackButton, LogoutButton ;

    JLayeredPane backPane;
    JLabel backLabel;

    ImageIcon Icon, backImage1, backImage3;
    Image backImage2;


    public Dashboard() {

        setSize(1280, 720);
        setLocation(60, 10);
        setTitle("Airline Reservation");
        setLayout(null);
        setResizable(false);
        Icon = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(Icon.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        backPane = new JLayeredPane();
        backPane.setBounds(0, 0, 1280, 720);
        add(backPane);

        backImage1 = new ImageIcon(ClassLoader.getSystemResource("Icons/PurpPlane.png"));
        backImage2 = backImage1.getImage().getScaledInstance(1280, 720, backImage2.SCALE_DEFAULT);
       // resizes the image  
       backImage3 = new ImageIcon(backImage2);      
       

       
       BookingButton = new JButton("Booking");
       BookingButton.setFont(new Font("Times New Roman", Font.BOLD, 30));
       BookingButton.setBackground(Color.red);
       BookingButton.setForeground(Color.WHITE);
       BookingButton.setBounds(400, 400, 200, 100);
       BookingButton.setFocusable(false);
       BookingButton.addMouseListener(this);
       
       FlightButton = new JButton("Flight");
       FlightButton.setFont(new Font("Times New Roman", Font.BOLD, 30));
       FlightButton.setBackground(Color.red);
       FlightButton.setForeground(Color.WHITE);
       FlightButton.setBounds(400, 500, 200, 100);
       FlightButton.setFocusable(false);
       FlightButton.addMouseListener(this);

       AccountButton = new JButton("Account");
       AccountButton.setFont(new Font("Times New Roman", Font.BOLD, 10));
       AccountButton.setBackground(Color.red);
       AccountButton.setForeground(Color.WHITE);
       AccountButton.setBounds(800, 10, 100, 30);
       AccountButton.setFocusable(false);
       AccountButton.addMouseListener(this);

       CalenderButton = new JButton("Calender");
       CalenderButton.setFont(new Font("Times New Roman", Font.BOLD, 10));
       CalenderButton.setBackground(Color.red);
       CalenderButton.setForeground(Color.WHITE);
       CalenderButton.setBounds(900, 10, 100, 30);
       CalenderButton.setFocusable(false);
       CalenderButton.addMouseListener(this);

       FeedBackButton= new JButton("Feedback");
       FeedBackButton.setFont(new Font("Times New Roman", Font.BOLD, 10));
       FeedBackButton.setBackground(Color.red);
       FeedBackButton.setForeground(Color.WHITE);
       FeedBackButton.setBounds(1000, 10, 100, 30);
       FeedBackButton.setFocusable(false);
       FeedBackButton.addMouseListener(this);

       LogoutButton = new JButton("Logout");
       LogoutButton.setFont(new Font("Times New Roman", Font.BOLD, 10));
       LogoutButton.setBackground(Color.red);
       LogoutButton.setForeground(Color.WHITE);
       LogoutButton.setBounds(1100, 10, 100, 30);
       LogoutButton.setFocusable(false);
       LogoutButton.addMouseListener(this);

       ExitButton = new JButton("Exit");
       ExitButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
       ExitButton.setBackground(Color.red);
       ExitButton.setForeground(Color.WHITE);
       ExitButton.setBounds(50, 600, 100, 50);
       ExitButton.setFocusable(false);
       ExitButton.addMouseListener(this);



        add(BookingButton);
        add(FlightButton);
        add(AccountButton);
        add(CalenderButton);
        add(FeedBackButton);
        add(LogoutButton);
        add(ExitButton);

        backLabel = new JLabel(backImage3);
        backLabel.setBounds(0,0,1280,720);
        add(backLabel);

       // add(backPane);
        setVisible(true);

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == BookingButton) {
            dispose();
            new FlightBookingFrame();  
        } else if (e.getSource() == FlightButton) {
            dispose();
            new FlightGUI();
        } else if (e.getSource() == AccountButton) {
            dispose();
            new AccountManagementFrame();
        } else if (e.getSource() == CalenderButton) {
            dispose();
            new Calender();
        }else if (e.getSource() == FeedBackButton) {
            dispose();
            new complainForm();
        } else if (e.getSource() == LogoutButton) {
            dispose();
            new Selection();
        }else if (e.getSource() == ExitButton) {
            dispose();
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == BookingButton) {
            BookingButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == FlightButton) {
            FlightButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == AccountButton) {
            AccountButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == FeedBackButton) {
            FeedBackButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == LogoutButton)   {
            LogoutButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == CalenderButton) {
            CalenderButton.setBackground(Color.DARK_GRAY);
        } else if (e.getSource() == ExitButton) {
            ExitButton.setBackground(Color.DARK_GRAY);
        }
    }
    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource() == BookingButton) {
            BookingButton.setBackground(Color.RED);
        } else if (e.getSource() == FlightButton) {
            FlightButton.setBackground(Color.RED);
        } else if (e.getSource() == AccountButton) {
            AccountButton.setBackground(Color.RED);
        } else if (e.getSource() == FeedBackButton) {
            FeedBackButton.setBackground(Color.RED);
        } else if (e.getSource() == LogoutButton)   {
            LogoutButton.setBackground(Color.RED);
        } else if (e.getSource() == CalenderButton) {
            CalenderButton.setBackground(Color.RED);
        } else if (e.getSource() == ExitButton) {
            ExitButton.setBackground(Color.RED);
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
    
    
}    