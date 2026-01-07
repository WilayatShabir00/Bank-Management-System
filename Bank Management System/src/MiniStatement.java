import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {
    
    String pin;
    String formno;
    JButton b1;
    JLabel bank,card,name,info,bal,email;
    
    MiniStatement (String pin,String formno) {
        
        this.pin = pin;
        this.formno = formno;
        
        setTitle("MiniStatement");
        setSize(400,600);
        setLocation(20,20);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);



        b1 = new JButton("Exit");
        b1.setBounds(250, 500, 100, 25);
        b1.setBackground(new Color(0,206,209));
        b1.setForeground(Color.BLACK);
        b1.addActionListener(this);
        c.add(b1);




        bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 100, 20);
        c.add(bank);



        name = new JLabel();
        name.setBounds(20, 80, 300, 20);
        c.add(name);



        email = new JLabel();
        email.setBounds(20, 100, 300, 20);
        c.add(email);


        card = new JLabel();
        card.setBounds(20, 120, 300, 20);
        c.add(card);



        info = new JLabel();
        info.setBounds(20, 105, 300, 200);
        c.add(info);



        bal = new JLabel();
        bal.setBounds(20, 380, 400, 20);
        c.add(bal);

        
        
        
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from signup where formno = '"+formno+"'");
            while(rs.next()){
                name.setText("Name:  " + rs.getString("name"));
            }
        }
        catch(Exception ex){

            ex.printStackTrace();
        
        }


        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from signup where formno = '"+formno+"'");
            while(rs.next()){
                email.setText("Email:  " + rs.getString("email"));
            }
        }
        catch(Exception ex){

            ex.printStackTrace();
        
        }

        
        
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '"+pin+"'");
            while(rs.next()){
                card.setText("Card Number:    " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        }
        catch(Exception ex){

            ex.printStackTrace();
        
        }

        try{
            int balance = 0;
            Conn c1  = new Conn();
            ResultSet rs = c1.s.executeQuery("SELECT * FROM bank where pin = '"+pin+"'");
            while(rs.next()){
                info.setText(info.getText() + "<html>"+rs.getString("date")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><html>");
                if(rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            bal.setText("Your total Balance is Rs "+balance);
        }catch(Exception e){
            e.printStackTrace();
        }




     


    }



    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(false);

    }


    
    
    public static void main(String[] args) {
        
        new MiniStatement("","").setVisible(true);
    }

}

