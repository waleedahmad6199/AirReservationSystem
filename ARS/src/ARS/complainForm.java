package ARS;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class complainForm extends JFrame implements ActionListener {
    ImageIcon title, backIcon;
    JLabel backgroundLabel, problem, name, email, adress, country, state, issue, msg, cont;
    JPanel black;
    JTextField namefeild, Countryfeild, mail, contact;
    JTextArea AddressArea, message;
    JButton back, submit;

    complainForm() {

        super("ARS Complaint Registration");
        setSize(1280, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        title = new ImageIcon(ClassLoader.getSystemResource("Icons/Planeicon.png"));
        setIconImage(title.getImage());
        setLayout(null);
        backIcon = new ImageIcon(ClassLoader.getSystemResource("Icons/complainback.jpg"));
        backgroundLabel = new JLabel(backIcon);
        backgroundLabel.setBounds(0, 0, 1280, 720);

        black = new JPanel();
        black.setBackground(Color.BLACK);
        black.setBounds(0, 130, 1280, 580);
        black.setBackground(new Color(0, 0, 0, 200));

        problem = new JLabel("Having Problems? Let us know!");
        problem.setForeground(Color.ORANGE);
        problem.setFont(new Font("Times New Roman", Font.BOLD, 50));
        problem.setBounds(290, 50, 850, 80);

        name = new JLabel("Enter Name:");
        name.setBounds(40, 160, 150, 40);
        name.setFont(new Font("Times New Roman", Font.BOLD, 22));
        name.setForeground(Color.WHITE);

        email = new JLabel("Enter Email:");
        email.setBounds(765, 270, 150, 40);
        email.setFont(new Font("Times New Roman", Font.BOLD, 22));
        email.setForeground(Color.WHITE);

        adress = new JLabel("Enter Address:");
        adress.setBounds(40, 380, 150, 40);
        adress.setFont(new Font("Times New Roman", Font.BOLD, 22));
        adress.setForeground(Color.WHITE);

        country = new JLabel("Enter Country:");
        country.setBounds(40, 270, 150, 40);
        country.setFont(new Font("Times New Roman", Font.BOLD, 22));
        country.setForeground(Color.WHITE);

        namefeild = new JTextField();
        namefeild.setBackground(Color.WHITE);
        namefeild.setForeground(Color.BLACK);
        namefeild.setBounds(220, 165, 170, 30);
        namefeild.setFont(new Font("Times New Roman",Font.BOLD,20));

        mail = new JTextField();
        mail.setBackground(Color.WHITE);
        mail.setForeground(Color.BLACK);
        mail.setBounds(920, 275, 170, 30);
        mail.setFont(new Font("Times New Roman",Font.BOLD,20));

        Countryfeild = new JTextField();
        Countryfeild.setBackground(Color.WHITE);
        Countryfeild.setForeground(Color.BLACK);
        Countryfeild.setBounds(220, 270, 150, 30);
        Countryfeild.setFont(new Font("Times New Roman",Font.BOLD,20));

        AddressArea = new JTextArea();
        AddressArea.setBackground(Color.WHITE);
        AddressArea.setForeground(Color.BLACK);
        AddressArea.setBounds(220, 385, 330, 150);
        AddressArea.setFont(new Font("Times New Roman",Font.BOLD,20));

        message = new JTextArea();
        message.setBackground(Color.WHITE);
        message.setForeground(Color.BLACK);
        message.setBounds(900, 385, 330, 150);
        message.setFont(new Font("Times New Roman",Font.BOLD,20));

        msg = new JLabel("Enter Details:");
        msg.setBounds(730, 380, 150, 40);
        msg.setFont(new Font("Times New Roman", Font.BOLD, 22));
        msg.setForeground(Color.WHITE);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(50, 605, 80, 30);
        back.setFocusable(false);
        back.setFocusable(false);
        back.addActionListener(this);

        submit = new JButton("SUBMIT!");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(1030, 605, 150, 30);
        submit.addActionListener(this);
        submit.setFocusable(false);
        submit.setFocusable(false);

        cont = new JLabel("Enter Contact no:");
        cont.setBounds(720, 160, 200, 40);
        cont.setFont(new Font("Times New Roman", Font.BOLD, 22));
        cont.setForeground(Color.WHITE);

        contact = new JTextField();
        contact.setBackground(Color.white);
        contact.setForeground(Color.black);
        contact.setBounds(920, 165, 150, 30);
        contact.setFont(new Font("Times New Roman",Font.BOLD,20));

        add(contact);
        add(cont);
        add(submit);
        add(back);
        add(msg);
        add(message);
        add(AddressArea);
        add(Countryfeild);
        add(mail);
        add(namefeild);
        add(country);
        add(adress);
        add(email);
        add(name);
        add(problem);
        add(black);
        add(backgroundLabel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            JOptionPane.showMessageDialog(null, "Your Complaint has been registered!", "ARS Complaint Registration",
                    JOptionPane.PLAIN_MESSAGE);
        }else if(e.getSource() == back){
            dispose();
            new Dashboard();
        }
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
}
