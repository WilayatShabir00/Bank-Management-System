import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, signup, clear;
    JTextField cardjt;
    JPasswordField pinjt;
    Container c = getContentPane();

    Login() {
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Autamated Teller Machine");
        Container c = getContentPane();
        c.setLayout(null);
        //c.setBackground(new Color(132, 77, 163));
        c.setBackground(new Color(0,206,209));

        Font f = new Font("Osward", Font.BOLD, 34);
        Font f1 = new Font("Raleway", Font.BOLD, 24);
        Font f2 = new Font("Raleway", Font.BOLD, 18);

        ImageIcon icon1 = new ImageIcon(ClassLoader.getSystemResource("logo11.jpg"));
        Image icon2 = icon1.getImage().getScaledInstance(200, 100, Image.SCALE_DEFAULT);
        ImageIcon icon3 = new ImageIcon(icon2);

        JLabel jbl1 = new JLabel(icon3);
        jbl1.setBounds(100, 40, 100, 100);
        c.add(jbl1);

        JLabel jbl2 = new JLabel("Welcome to ATM");
        jbl2.setBounds(220, 40, 400, 100);
        jbl2.setForeground(Color.WHITE);
        jbl2.setFont(f);
        c.add(jbl2);

        JLabel cardno = new JLabel("Card No: ");
        cardno.setBounds(120, 190, 150, 30);
        cardno.setForeground(Color.WHITE);
        cardno.setFont(f1);

        c.add(cardno);

        cardjt = new JTextField();
        cardjt.setBounds(250, 190, 250, 30);
        cardjt.setFont(new Font("Arial", Font.BOLD, 20));
        c.add(cardjt);

        JLabel pin = new JLabel("Pin: ");
        pin.setBounds(120, 250, 150, 30);
        pin.setFont(f1);
        pin.setForeground(Color.WHITE);
        c.add(pin);

        pinjt = new JPasswordField();
        pinjt.setBounds(250, 250, 250, 30);
        c.add(pinjt);

        login = new JButton("Login");
        login.setBounds(250, 330, 108, 30);
        login.setBackground(Color.WHITE);
        login.setForeground(new Color(0,206,209));
        login.setFont(f2);
        login.addActionListener(this);
        c.add(login);

        clear = new JButton("Clear");
        clear.setBounds(390, 330, 108, 30);
        clear.setBackground(Color.WHITE);
        clear.setForeground(new Color(0,206,209));
        clear.setFont(f2);
        clear.addActionListener(this);
        c.add(clear);

        signup = new JButton("Signup");
        signup.setBounds(250, 400, 250, 30);
        signup.setBackground(Color.WHITE);
        signup.setForeground(new Color(0,206,209));
        signup.setFont(f2);
        signup.addActionListener(this);
        c.add(signup);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clear) {
            cardjt.setText("");
            pinjt.setText("");

        }

        else if (e.getSource() == login) {

            if(cardjt.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Card Number is required");
            }
            else if(pinjt.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Pin is required");
            }

            Conn c1 = new Conn();
            String cardno = cardjt.getText();
            String pin = pinjt.getText();
            String formno;
            String q = "select * from login where cardnumber = '" + cardno + "' and pin = '" + pin + "'";

            try {
                ResultSet rs = c1.s.executeQuery(q);
                if (rs.next()) {
                    formno = rs.getString("formno");
                    setVisible(false);
                    new Transactions(pin,formno).setVisible(true);
                    
                } 
                
                else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }
            } 
            
            
            catch (Exception ea) {
                ea.printStackTrace();
            }
        }

        else if (e.getSource() == signup) {

            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }

}