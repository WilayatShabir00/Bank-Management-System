import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {

    JRadioButton r1,r2,r3,r4;
    ButtonGroup groupaccount;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit, cancel;
    String formno;

    SignupThree(String formno) {

        this.formno = formno;
        
        setSize(850, 820);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("New Account Application Form - Page 3");
        Container c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        
        
        
        
        
        
        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setBounds(280, 40, 400, 40);
        l1.setFont(new Font("Raleway",Font.BOLD,24));
        l1.setForeground(new Color(0,206,209));
        c.add(l1);

        JLabel type = new JLabel("Account Type");
        type.setBounds(100, 140, 200, 30);
        type.setFont(new Font("Raleway",Font.BOLD,24));
        type.setForeground(new Color(0,206,209));
        c.add(type);

        r1 = new JRadioButton("Saving Account");
        r1.setBounds(100, 180, 150, 20);
        r1.setFont(new Font("Raleway",Font.BOLD,16));
        r1.setForeground(new Color(0,206,209));
        r1.setBackground(Color.WHITE);
        c.add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setBounds(350, 180, 250, 20);
        r2.setFont(new Font("Raleway",Font.BOLD,16));
        r2.setForeground(new Color(0,206,209));
        r2.setBackground(Color.WHITE);
        c.add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setBounds(100, 220, 150, 20);
        r3.setFont(new Font("Raleway",Font.BOLD,16));
        r3.setForeground(new Color(0,206,209));
        r3.setBackground(Color.WHITE);
        c.add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setBounds(350, 220, 250, 20);
        r4.setFont(new Font("Raleway",Font.BOLD,16));
        r4.setForeground(new Color(0,206,209));
        r4.setBackground(Color.WHITE);
        c.add(r4);

        groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);

        
        
        
        
        
        JLabel card = new JLabel("Card Number:");
        card.setBounds(100, 300, 200, 40);
        card.setFont(new Font("Raleway",Font.BOLD,24));
        card.setForeground(new Color(0,206,209));
        c.add(card);

        JLabel carddetails = new JLabel("Your 16 Digit Card Number:");
        carddetails.setBounds(100, 330, 200, 40);
        carddetails.setFont(new Font("Raleway",Font.BOLD,14));
        carddetails.setForeground(new Color(0,206,209));
        c.add(carddetails);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-4114");
        number.setBounds(330, 300, 400, 40);
        number.setFont(new Font("Raleway",Font.BOLD,24));
        number.setForeground(new Color(0,206,209));
        c.add(number);



        
        
        
        
        JLabel pin = new JLabel("PIN:");
        pin.setBounds(100, 370, 200, 40);
        pin.setFont(new Font("Raleway",Font.BOLD,24));
        pin.setForeground(new Color(0,206,209));
        c.add(pin);

        JLabel pdetails = new JLabel("Your 4 Digit PIN:");
        pdetails.setBounds(100, 400, 200, 40);
        pdetails.setFont(new Font("Raleway",Font.BOLD,14));
        pdetails.setForeground(new Color(0,206,209));
        c.add(pdetails);

        JLabel pnumber = new JLabel("XXXX");
        pnumber.setBounds(330, 370, 400, 40);
        pnumber.setFont(new Font("Raleway",Font.BOLD,24));
        pnumber.setForeground(new Color(0,206,209));
        c.add(pnumber);

        
        
        
        
        
        
        
        
        JLabel services = new JLabel("Services Required");
        services.setBounds(100, 450, 250, 40);
        services.setFont(new Font("Raleway",Font.BOLD,24));
        services.setForeground(new Color(0,206,209));
        c.add(services);

        c1 = new JCheckBox("ATM Card");
        c1.setBounds(100, 500, 150, 20);
        c1.setFont(new Font("Raleway",Font.BOLD,16));
        c1.setForeground(new Color(0,206,209));
        c1.setBackground(Color.WHITE);
        c.add(c1);

        c2 = new JCheckBox("Internet Banking ");
        c2.setBounds(350, 500, 250, 20);
        c2.setFont(new Font("Raleway",Font.BOLD,16));
        c2.setForeground(new Color(0,206,209));
        c2.setBackground(Color.WHITE);
        c.add(c2);

        c3 = new JCheckBox("Mobile Banking ");
        c3.setBounds(100, 550, 150, 20);
        c3.setFont(new Font("Raleway",Font.BOLD,16));
        c3.setForeground(new Color(0,206,209));
        c3.setBackground(Color.WHITE);
        c.add(c3);

        c4 = new JCheckBox("Email & SMS Alerts");
        c4.setBounds(350, 550, 250, 20);
        c4.setFont(new Font("Raleway",Font.BOLD,16));
        c4.setForeground(new Color(0,206,209));
        c4.setBackground(Color.WHITE);
        c.add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setBounds(100, 600, 150, 20);
        c5.setFont(new Font("Raleway",Font.BOLD,16));
        c5.setForeground(new Color(0,206,209));
        c5.setBackground(Color.WHITE);
        c.add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setBounds(350, 600, 150, 20);
        c6.setFont(new Font("Raleway",Font.BOLD,16));
        c6.setForeground(new Color(0,206,209));
        c6.setBackground(Color.WHITE);
        c.add(c6);

        c7 = new JCheckBox("I hereby declare that the given details are correct");
        c7.setBounds(100, 680, 600, 20);
        c7.setFont(new Font("Raleway",Font.BOLD,16));
        c7.setForeground(new Color(0,206,209));
        c7.setBackground(Color.WHITE);
        c.add(c7);




        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway",Font.BOLD,18));
        submit.setBackground(new Color(0,206,209));
        submit.setForeground(Color.WHITE);
        submit.setBounds(230, 720, 100, 30);
        c.add(submit);
        submit.addActionListener(this);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Raleway",Font.BOLD,18));
        cancel.setBackground(new Color(0,206,209));
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(420, 720, 100, 30);
        c.add(cancel);
        cancel.addActionListener(this);


        setVisible(true);

    }
    
    
    
    
    
    
    
    
    
    
    
    @Override
    public void actionPerformed(ActionEvent e) {

        String accountType = null;
        if(r1.isSelected()){ 
            accountType = "Saving Account";
        }
        else if(r2.isSelected()){ 
            accountType = "Fixed Deposit Account";
        }
        else if(r3.isSelected()){ 
            accountType = "Current Account";
        }else if(r4.isSelected()){ 
            accountType = "Recurring Deposit Account";
        }

        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 5040936000000000L;
        String cardno = "" + Math.abs(first7);

        long first3 = (ran.nextLong() % 9000L) + 1000L;
        String pin = "" + Math.abs(first3);

        String facility = "";
        if(c1.isSelected()){ 
            facility = facility + "   ATM Card";
        }
        if(c2.isSelected()){ 
            facility = facility + "   Internet Banking";
        }
        if(c3.isSelected()){ 
            facility = facility + "   Mobile Banking";
        }
        if(c4.isSelected()){ 
            facility = facility + "   EMAIL Alerts";
        }
        if(c5.isSelected()){ 
            facility = facility + "   Cheque Book";
        }
        if(c6.isSelected()){ 
            facility = facility + "   E-Statement";
        }




        try {

            if(e.getSource()==submit){

            if(groupaccount.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Select an Account");
            }
            else if (!c1.isSelected() && !c2.isSelected() && !c3.isSelected() &&
            !c4.isSelected() && !c5.isSelected() && !c6.isSelected() ) {
            JOptionPane.showMessageDialog(null, "Select a Service");
            }
            else if (!c7.isSelected()) {

                JOptionPane.showMessageDialog(null, "Select the declaration");

            }
            else{
                Conn c1 = new Conn();
                String q1 = "insert into signupthree values('"+formno+"','"+accountType+"','"+cardno+"','"+pin+"','"+facility+"')";  
                String q2 = "insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
                c1.s.executeUpdate(q1);
                c1.s.executeUpdate(q2);
                JOptionPane.showMessageDialog(null, "Card Number: " + cardno + "\n Pin:"+ pin);
                
                new Deposit(pin,formno).setVisible(true);
                setVisible(false);
            }
        
        }else if(e.getSource()==cancel){
            setVisible(false);
            new Login().setVisible(true);
        }

        }
        catch (Exception ex) {

            ex.printStackTrace();
        }
    }
    
   
   
   
   
   
   
   
   
   
   
   
   
    public static void main(String[] args) {
         
        new SignupThree("");
    }

    
}
