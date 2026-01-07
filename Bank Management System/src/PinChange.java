import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {

    String pin;
    String formno;
    JLabel lblrepin,lblnew,lbl;
    JButton change,back;
    JPasswordField pinc,newpin;

    PinChange (String pin,String formno) {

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






        lbl = new JLabel("CHANGE YOUR PIN");
        lbl.setForeground(Color.BLACK);
        lbl.setFont(new Font("System", Font.BOLD, 16));
        lbl.setBounds(305,380,700,35);
        l2.add(lbl);


        lblnew = new JLabel("NEW PIN:");
        lblnew.setForeground(Color.BLACK);
        lblnew.setFont(new Font("System", Font.BOLD, 16));
        lblnew.setBounds(207,430,150,35);
        l2.add(lblnew);

        lblrepin = new JLabel("Re-Enter New PIN:");
        lblrepin.setForeground(Color.BLACK);
        lblrepin.setFont(new Font("System", Font.BOLD, 16));
        lblrepin.setBounds(207,460,200,35);
        l2.add(lblrepin);





        pinc = new JPasswordField();
        pinc.setFont(new Font("Raleway", Font.BOLD, 25));
        pinc.setBounds(390,430,180,25);
        pinc.setBackground(new Color(0, 206, 209));
        pinc.setForeground(Color.BLACK);
        l2.add(pinc);


        newpin = new JPasswordField();
        newpin.setFont(new Font("Raleway", Font.BOLD, 25));
        newpin.setBounds(390,460,180,25);
        newpin.setBackground(new Color(0, 206, 209));
        newpin.setForeground(Color.BLACK);
        l2.add(newpin);




        change = new JButton("CHANGE");
        change.addActionListener(this);
        change.setBounds(430,588,150,35);
        change.setBackground(new Color(0, 206, 209));
        change.setForeground(Color.BLACK);
        l2.add(change);


        back = new JButton("BACK");
        back.addActionListener(this);
        back.setBounds(430,633,150,35);
        back.setBackground(new Color(0, 206, 209));
        back.setForeground(Color.BLACK);
        l2.add(back);


    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try{        
            String npin = pinc.getText();
            String rpin = newpin.getText();
            
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }
            
            if(e.getSource() == change){
                if (pinc.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Enter New PIN");
                }
                else if (newpin.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Re-Enter new PIN");
                }
                else {
                    Conn c1 = new Conn();
                    String q1 = "update bank set pin = '"+rpin+"' where pin = '"+pin+"' ";
                    String q2 = "update login set pin = '"+rpin+"' where pin = '"+pin+"' ";
                    String q3 = "update signupthree set pin = '"+rpin+"' where pin = '"+pin+"' ";

                    c1.s.executeUpdate(q1);
                    c1.s.executeUpdate(q2);
                    c1.s.executeUpdate(q3);

                    JOptionPane.showMessageDialog(null, "PIN changed successfully");
                    setVisible(false);
                    new Transactions(rpin,formno).setVisible(true);
                }
            
            }else {
                new Transactions(pin,formno).setVisible(true);
                setVisible(false);
            }
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        
        new PinChange("","").setVisible(true);;
    }

   
}
