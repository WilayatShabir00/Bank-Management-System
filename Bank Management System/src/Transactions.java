import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Transactions extends JFrame implements ActionListener{

    JLabel l1;
    JButton deposit, withdrawel, fastcash, minis, pinchange, balance, exit;
    String pin;
    String formno;
    
    Transactions (String pin,String formno) {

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
        




        l1 = new JLabel("Please Select Your Transaction");
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(235,400,700,35);
        l2.add(l1);


        
        
        
        deposit = new JButton("DEPOSIT");
        deposit.setBounds(200,499,150,35);
        deposit.setBackground(new Color(0,206,209));
        deposit.setForeground(Color.BLACK);
        deposit.addActionListener(this);
        l2.add(deposit);


        withdrawel = new JButton("CASH WITHDRAWL");
        withdrawel.setBounds(440,499,150,35);
        withdrawel.setBackground(new Color(0,206,209));
        withdrawel.setForeground(Color.BLACK);
        withdrawel.addActionListener(this);
        l2.add(withdrawel);


        fastcash = new JButton("FAST CASH");
        fastcash.setBounds(195,543,150,35);
        fastcash.setBackground(new Color(0,206,209));
        fastcash.setForeground(Color.BLACK);
        fastcash.addActionListener(this);
        l2.add(fastcash);


        minis = new JButton("MINI STATEMENT");
        minis.setBounds(443,543,150,35);
        minis.setBackground(new Color(0,206,209));
        minis.setForeground(Color.BLACK);
        minis.addActionListener(this);
        l2.add(minis);


        pinchange = new JButton("PIN CHANGE");
        pinchange.setBounds(190,588,150,35);
        pinchange.setBackground(new Color(0,206,209));
        pinchange.setForeground(Color.BLACK);
        pinchange.addActionListener(this);
        l2.add(pinchange);


        balance = new JButton("BALANCE ENQUIRY");
        balance.setBounds(445,588,150,35);
        balance.setBackground(new Color(0,206,209));
        balance.setForeground(Color.BLACK);
        balance.addActionListener(this);
        l2.add(balance);


        exit = new JButton("EXIT");
        exit.setBounds(447,633,150,35);
        exit.setBackground(new Color(0,206,209));
        exit.setForeground(Color.BLACK);
        exit.addActionListener(this);
        l2.add(exit);
        
        
        
        
        setVisible(true);
    }



    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == exit) {
            System.exit(0);
        }
        else if (e.getSource() == deposit) {
            setVisible(false);
            new Deposit(pin,formno).setVisible(true);
        }
        else if (e.getSource() == withdrawel) {
            setVisible(false);
            new Withdrawel(pin,formno).setVisible(true);
        }
        else if (e.getSource() == fastcash) {
            setVisible(false);
            new FastCash(pin,formno).setVisible(true);
        }
        else if (e.getSource() == pinchange) {
            setVisible(false);
            new PinChange(pin,formno).setVisible(true);
        }
        else if (e.getSource() == balance) {
            setVisible(false);
            new BalanceEnquiry(pin,formno).setVisible(true);
        }
        else if (e.getSource() == minis) {
            new MiniStatement(pin,formno).setVisible(true);
        }

    }
    
    
    public static void main(String[] args) {
        
        new Transactions("","");
    }


   
}
