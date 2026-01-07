import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import com.toedter.calendar.JDateChooser;;

public class SignupOne extends JFrame implements ActionListener {

    JTextField nameTextField,fnamTextField,emailTextField,stateTextField,citytTextField,pincodeTextField,addressTextField;
    JRadioButton male, female, married, unmarried, other;
    JButton next ;
    ButtonGroup gendeButtonGroup, gmaritalButtonGroup;
    long random;
    JDateChooser datechooser;

    SignupOne(){
        setSize(850, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Autamated Teller Machine");
        Container c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        Font f1 = new Font("Raleway",Font.BOLD,20);


        Random ran = new Random();
        random = Math.abs((ran.nextLong() %9000L) + 1000L );

        JLabel formno = new JLabel("Application No: " + random);
        formno.setFont(new Font("Raleway",Font.BOLD,42));
        formno.setBounds(200, 20, 600,60 );
        formno.setForeground(new Color(0,206,209));
        c.add(formno);
       
        JLabel personalDetails = new JLabel("Page 1: Personal Details");
        personalDetails.setFont(new Font("Raleway",Font.BOLD,24));
        personalDetails.setBounds(260, 90, 400,30 );
        personalDetails.setForeground(new Color(0,206,209));
        c.add(personalDetails);

        JLabel name = new JLabel("Name: ");
        name.setFont(new Font("Raleway",Font.BOLD,22));
        name.setBounds(80, 145, 400,30 );
        name.setForeground(new Color(0,206,209));
        c.add(name);

        nameTextField = new JTextField();
        nameTextField.setFont(f1);
        nameTextField.setBounds(280, 150, 500, 30);
        c.add(nameTextField);

        JLabel fname = new JLabel("Father's Name: ");
        fname.setFont(new Font("Raleway",Font.BOLD,22));
        fname.setBounds(80, 195, 200,30 );
        fname.setForeground(new Color(0,206,209));
        c.add(fname);

        fnamTextField = new JTextField();
        fnamTextField.setFont(f1);
        fnamTextField.setBounds(280, 200, 500, 30);
        c.add(fnamTextField);


        JLabel dob = new JLabel("Date of Birth: ");
        dob.setFont(new Font("Raleway",Font.BOLD,22));
        dob.setBounds(80, 245, 200,30 );
        dob.setForeground(new Color(0,206,209));
        c.add(dob);

        datechooser = new JDateChooser();
        datechooser.setBounds(280, 250, 500, 30);
        datechooser.setFont(f1);
        c.add(datechooser);

        JLabel gender = new JLabel("Gender: ");
        gender.setFont(new Font("Raleway",Font.BOLD,22));
        gender.setBounds(80, 295, 200,30 );
        gender.setForeground(new Color(0,206,209));
        c.add(gender);
        
        male = new JRadioButton("Male");
        male.setBackground(Color.WHITE);
        male.setBounds(280, 300, 150, 30);
        male.setFont(f1);
        male.setForeground(new Color(0,206,209));
        c.add(male);

        female = new JRadioButton("Female");
        female.setBackground(Color.WHITE);
        female.setBounds(450, 300, 150, 30);
        female.setFont(f1);
        female.setForeground(new Color(0,206,209));
        c.add(female);

        gendeButtonGroup = new ButtonGroup();
        gendeButtonGroup.add(female);
        gendeButtonGroup.add(male);


        JLabel email = new JLabel("Email: ");
        email.setFont(new Font("Raleway",Font.BOLD,22));
        email.setBounds(80, 345, 200,30 );
        email.setForeground(new Color(0,206,209));
        c.add(email);

        emailTextField = new JTextField();
        emailTextField.setFont(f1);
        emailTextField.setBounds(280, 350, 500, 30);
        c.add(emailTextField);

        JLabel marital = new JLabel("Marital Status: ");
        marital.setFont(new Font("Raleway",Font.BOLD,22));
        marital.setBounds(80, 395, 200,30 );
        marital.setForeground(new Color(0,206,209));
        c.add(marital);

        married = new JRadioButton("Married");
        married.setBackground(Color.WHITE);
        married.setBounds(280, 400, 150, 30);
        married.setFont(f1);
        married.setForeground(new Color(0,206,209));
        c.add(married);

        unmarried = new JRadioButton("Single");
        unmarried.setBackground(Color.WHITE);
        unmarried.setBounds(450, 400, 150, 30);
        unmarried.setFont(f1);
        unmarried.setForeground(new Color(0,206,209));
        c.add(unmarried);

        other = new JRadioButton("Other");
        other.setBackground(Color.WHITE);
        other.setBounds(650, 400, 150, 30);
        other.setFont(f1);
        other.setForeground(new Color(0,206,209));
        c.add(other);


        gmaritalButtonGroup = new ButtonGroup();
        gmaritalButtonGroup.add(unmarried);
        gmaritalButtonGroup.add(married);
        gmaritalButtonGroup.add(other);



        JLabel address = new JLabel("Address: ");
        address.setFont(new Font("Raleway",Font.BOLD,22));
        address.setBounds(80, 445, 200,30 );
        address.setForeground(new Color(0,206,209));
        c.add(address);

        addressTextField = new JTextField();
        addressTextField.setFont(f1);
        addressTextField.setBounds(280, 450, 500, 30);
        c.add(addressTextField);

        JLabel city = new JLabel("City: ");
        city.setFont(new Font("Raleway",Font.BOLD,22));
        city.setBounds(80, 495, 200,30 );
        city.setForeground(new Color(0,206,209));
        c.add(city);

        citytTextField = new JTextField();
        citytTextField.setFont(f1);
        citytTextField.setBounds(280, 500, 500, 30);
        c.add(citytTextField);

        JLabel state = new JLabel("State: ");
        state.setFont(new Font("Raleway",Font.BOLD,22));
        state.setBounds(80, 545, 200,30 );
        state.setForeground(new Color(0,206,209));
        c.add(state);

        stateTextField = new JTextField();
        stateTextField.setFont(f1);
        stateTextField.setBounds(280, 550, 500, 30);
        c.add(stateTextField);

        JLabel pincode = new JLabel("Pin Code: ");
        pincode.setFont(new Font("Raleway",Font.BOLD,22));
        pincode.setBounds(80, 595, 200,30 );
        pincode.setForeground(new Color(0,206,209));
        c.add(pincode);

        pincodeTextField = new JTextField();
        pincodeTextField.setFont(f1);
        pincodeTextField.setBounds(280, 600, 500, 30);
        c.add(pincodeTextField);

        next = new JButton("Next");
        next.setFont(f1);
        next.setBackground(new Color(0,206,209));
        next.setForeground(Color.WHITE);
        next.setBounds(675, 680, 100, 30);
        c.add(next);
        next.addActionListener(this);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        String formno = ""+random;
        String name = nameTextField.getText();
        String fname = fnamTextField.getText();
        String dob = ((JTextField) datechooser.getDateEditor().getUiComponent()).getText();
        String email = emailTextField.getText();
        String city = citytTextField.getText();
        String state = stateTextField.getText();
        String address = addressTextField.getText();
        String pin = pincodeTextField.getText();
        String gender = null;
        if(male.isSelected()){
            gender = "Male";
        } else if(female.isSelected()){
            gender = "Female";
        }
        String marital = null;
        if(married.isSelected()){
            marital = "Married";
        } else if (unmarried.isSelected()){
            marital = "Unmarried";
        } else if(other.isSelected()){
            marital = "Other";
        }
        try {

            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }
            else if(fname.equals("")){
                JOptionPane.showMessageDialog(null, "Father's Name is required");
            }
            else if(dob.equals("")){
                JOptionPane.showMessageDialog(null, "DOB is required");
            }
            else if(gendeButtonGroup.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Gender is required");
            }
            else if(email.equals("")){
                JOptionPane.showMessageDialog(null, "Email is required");
            }
            else if(gmaritalButtonGroup.getSelection() == null ){
                JOptionPane.showMessageDialog(null, "Marital Status is required");
            }
            else if(address.equals("")){
                JOptionPane.showMessageDialog(null, "Address is required");
            }
            else if(city.equals("")){
                JOptionPane.showMessageDialog(null, "City is required");
            }
            else if(state.equals("")){
                JOptionPane.showMessageDialog(null, "State is required");
            }
            else if(pin.equals("")){
                JOptionPane.showMessageDialog(null, "PinCode is required");
            }
            else {
                //4, execute query
                Conn c = new Conn();
                String query = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+email+"','"+address+"','"+state+"','"+city+"','"+pin+"','"+gender+"','"+dob+"','"+marital+"')";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }
        } catch (Exception ee){
            ee.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new SignupOne();
    }
   
}
