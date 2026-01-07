import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;


public class FastCash extends JFrame implements ActionListener {

    JLabel l1;
    JButton oneh, fiveh, oneth, twoth, fiveth, tenth, back;
    String pin;
    String formno;
    
    FastCash (String pin,String formno) {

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
        




        l1 = new JLabel("SELECT WITHDRAWL AMOUNT");
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(235,400,700,35);
        l2.add(l1);


        
        
        
        oneh = new JButton("RS 100");
        oneh.setBounds(200,499,150,35);
        oneh.setBackground(new Color(0,206,209));
        oneh.setForeground(Color.BLACK);
        oneh.addActionListener(this);
        l2.add(oneh);


        fiveh = new JButton("RS 500");
        fiveh.setBounds(440,499,150,35);
        fiveh.setBackground(new Color(0,206,209));
        fiveh.setForeground(Color.BLACK);
        fiveh.addActionListener(this);
        l2.add(fiveh);


        oneth = new JButton("RS 1000");
        oneth.setBounds(195,543,150,35);
        oneth.setBackground(new Color(0,206,209));
        oneth.setForeground(Color.BLACK);
        oneth.addActionListener(this);
        l2.add(oneth);


        twoth = new JButton("RS 2000");
        twoth.setBounds(443,543,150,35);
        twoth.setBackground(new Color(0,206,209));
        twoth.setForeground(Color.BLACK);
        twoth.addActionListener(this);
        l2.add(twoth);


        fiveth = new JButton("RS 5000");
        fiveth.setBounds(190,588,150,35);
        fiveth.setBackground(new Color(0,206,209));
        fiveth.setForeground(Color.BLACK);
        fiveth.addActionListener(this);
        l2.add(fiveth);


        tenth = new JButton("RS 10000");
        tenth.setBounds(445,588,150,35);
        tenth.setBackground(new Color(0,206,209));
        tenth.setForeground(Color.BLACK);
        tenth.addActionListener(this);
        l2.add(tenth);


        back = new JButton("BACK");
        back.setBounds(447,633,150,35);
        back.setBackground(new Color(0,206,209));
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        l2.add(back);
        
        
        
        
        setVisible(true);
    }



    
    
    
    
    
    
    
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == back) {
            setVisible(false);
            new Transactions(pin,formno).setVisible(true);
        }
        try {

            String amount = ((JButton)e.getSource()).getText().substring(3); 
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pin+"'");
            int balance = 0;
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            } 
            if (e.getSource() != back && balance < Integer.parseInt(amount)) {
                JOptionPane.showMessageDialog(null, "Insuffient Balance");
                return;
            }
            else{
                Date date = new Date();
                c.s.executeUpdate("insert into bank values('"+pin+"', '"+date+"', 'Withdraw', '"+amount+"')");
                JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
                    
                setVisible(false);
                new Transactions(pin,formno).setVisible(true);
            }

        }
        catch (Exception ex) {

            ex.printStackTrace();

        }
         
    }
    
    
    
    
    
    
    
    public static void main(String[] args) {
        
        new FastCash("","");
    }
}
