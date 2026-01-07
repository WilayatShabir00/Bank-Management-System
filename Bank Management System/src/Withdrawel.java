import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class Withdrawel extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField amount;
    JButton withdraw, back;
    String pin;
    String formno;

    Withdrawel (String pin,String formno) {

        this.pin = pin;
        this.formno = formno;

        setSize(960, 850);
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

        l1 = new JLabel("ENTER AMOUNT YOU WANT TO WITHDRAW");
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("System", Font.BOLD, 16));
        l1.setBounds(215, 375, 400, 35);
        l2.add(l1);

        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(215, 420, 320, 25);
        amount.setBackground(new Color(0, 206, 209));
        amount.setForeground(Color.BLACK);
        l2.add(amount);

        withdraw = new JButton("WITHDRAW");
        withdraw.setBounds(442, 580, 150, 35);
        withdraw.setBackground(new Color(0, 206, 209));
        withdraw.setForeground(Color.BLACK);
        withdraw.addActionListener(this);
        l2.add(withdraw);

        back = new JButton("BACK");
        back.setBounds(442, 625, 150, 35);
        back.setBackground(new Color(0, 206, 209));
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        l2.add(back);

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        try {
            
            String number = amount.getText();
            Date date = new Date();
            if(e.getSource()==withdraw){
                if( amount.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter the Amount to you want to Withdraw");
                }else{
                    Conn c1 = new Conn();
                    c1.s.executeUpdate("insert into bank values('"+pin+"', '"+date+"', 'Withdraw', '"+number+"')");
                    JOptionPane.showMessageDialog(null, "Rs. "+number+" Withdrawed Successfully");
                    setVisible(false);
                    new Transactions(pin,formno).setVisible(true);
                }
            }
            
            else if (e.getSource() == back) {
                setVisible(false);
                new Transactions(pin,formno).setVisible(true);
            }
        } 
        
        catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {

        new Withdrawel("","");
    }

}
