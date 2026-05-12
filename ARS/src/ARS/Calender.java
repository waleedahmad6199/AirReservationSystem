package ARS;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseListener;
import javax.swing.*;

import com.toedter.calendar.JCalendar;


public class Calender extends JFrame implements MouseListener{

    public JCalendar calendar;
    public JButton backButton;
    public JLayeredPane backPane;

    public Calender() {

        setTitle("Calender");
        setSize(600, 520);
        setLocation(400,100);
        setResizable(false);
        setUndecorated(false);

        ImageIcon CalenderIcon = new ImageIcon(ClassLoader.getSystemResource("Icons/Calendericon.png"));
        setIconImage(CalenderIcon.getImage());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calendar = new JCalendar();

        calendar.setFont(new Font("Times New Roman",Font.BOLD,18));
        calendar.setDecorationBordersVisible(true);
        calendar.setFocusable(false);
        calendar.setBackground(Color.BLUE);
        calendar.setForeground(Color.RED);
        calendar.setTodayButtonVisible(true);
        calendar.setWeekOfYearVisible(false);
        calendar.setBounds(0,0,500,400);

        
        backButton = new JButton("Back");
        backButton.setBounds(10,400,100,40);
        backButton.setBackground(Color.RED);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font("Times New Roman",Font.BOLD,25));
        backButton.addMouseListener(this);
        backButton.setFocusable(false);
        
        add(backButton);
        getContentPane().add(calendar);
        getContentPane().setBackground(Color.BLACK);
        setVisible(true);
    }

    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        if(e.getSource()==backButton) {
            dispose();
            new Dashboard();
        }
    }

    @Override
    public void mousePressed(java.awt.event.MouseEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mousePressed'");
    }

    @Override
    public void mouseReleased(java.awt.event.MouseEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mouseReleased'");
    }

    @Override
    public void mouseEntered(java.awt.event.MouseEvent e) {
        if(e.getSource()==backButton) {
            backButton.setBackground(Color.DARK_GRAY);
        }
    }

    @Override
    public void mouseExited(java.awt.event.MouseEvent e) {
        if(e.getSource()==backButton) {
            backButton.setBackground(Color.RED);
        }
    }

    
    
}

