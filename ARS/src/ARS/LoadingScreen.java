package ARS;

import java.awt.*;
import javax.swing.*;
 
public class LoadingScreen extends JFrame {

    JLabel text = new JLabel("AIRLINE RESERVATION");
    JProgressBar progressBar = new JProgressBar();
    JLabel message = new JLabel();//Crating a JLabel for displaying the message

    public LoadingScreen() {
        createGUI();
        addText();
        addProgressBar();
        runningPBar();
    }

    public void createGUI() {
        getContentPane().setLayout(null);
        setUndecorated(true);
        setSize(500,500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLUE);
        setVisible(true);
 
    }


    public void addText() {
        text.setFont(new Font("Times New Roman",Font.BOLD,30));
        text.setBounds(50,225,400,50);
        text.setForeground(Color.WHITE);
        add(text);
    }

    public void addMessage() {
        message.setBounds(250,320,200,40);//Setting the size and location of the label
        message.setForeground(Color.black);//Setting foreground Color
        message.setFont(new Font("Times New Roman",Font.BOLD,15));//Setting font properties
        add(message);//adding label to the frame
    }

    public void addProgressBar() {
        progressBar.setBounds(10,485,480,15);
        progressBar.setBorderPainted(true);
        progressBar.setStringPainted(true);
        progressBar.setBackground(Color.WHITE);
        progressBar.setForeground(Color.BLACK);
        progressBar.setValue(0);
        add(progressBar);
    }

    public void runningPBar() {
        int i=0;//Creating an integer variable and intializing it to 0
        while( i<=100)
        {
            try{
                Thread.sleep(20);//Pausing execution for 50 milliseconds
                progressBar.setValue(i);//Setting value of Progress Bar
                message.setText("LOADING "+Integer.toString(i)+"%");//Setting text of the message JLabel
                i++;
                if(i==100)
                    dispose();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
