import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;


public class BalanceEnquiry extends JFrame implements ActionListener {

    String pin;
    String formno;
    JLabel l1;
    JButton back;

    BalanceEnquiry (String pin,String formno) {

        this.pin = pin;
        this.formno = formno;

        setSize(960,850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.setLayout(null);
        setUndecorated(true);




        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("atmm.png"));
        Image i2 = i1.getImage().getScaledInstance(1000, 860, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l2 = new JLabel(i3);
        l2.setBounds(0, 0, 960, 860);
        c.add(l2);





        l1 = new JLabel();
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(222,400,700,35);
        l2.add(l1);





        back = new JButton("BACK");
        back.setBounds(442,633,150,35);
        back.setBackground(new Color(0,206,209));
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        l2.add(back);





        int balance = 0;

        try {

            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pin+"'");
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            } 

        }
        catch (Exception ex) {

            ex.printStackTrace();

        }
        l1.setText("Your Current Account Balance is Rs "+balance);
        System.out.println(balance);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
       
        setVisible(false);
        new Transactions(pin,formno).setVisible(true);
        
    }








    
    public static void main(String[] args) {
        
        new BalanceEnquiry("","").setVisible(true);;
    }

    
}
