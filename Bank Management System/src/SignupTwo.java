import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {

    JTextField pannumbertTextField, aadharTextField;
    JRadioButton syes, sno, eyes, eno;
    JButton next ;
    @SuppressWarnings("rawtypes")
    JComboBox religion, category, income, education, occupation;
    ButtonGroup existingButtonGroup, seniorButtonGroup;
    String formno;

    SignupTwo(String formno){

        this.formno = formno;

        setSize(850, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("New Account Application Form - Page 2");
        Container c = getContentPane();
        c.setLayout(null);
        c.setBackground(Color.WHITE);

        Font f1 = new Font("Raleway",Font.BOLD,20);
       
        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,24));
        additionalDetails.setBounds(260, 90, 400,30 );
        additionalDetails.setForeground(new Color(0,206,209));
        c.add(additionalDetails);

        JLabel religionlbl = new JLabel("Religion: ");
        religionlbl.setFont(new Font("Raleway",Font.BOLD,22));
        religionlbl.setBounds(80, 145, 400,30 );
        religionlbl.setForeground(new Color(0,206,209));
        c.add(religionlbl);

        String valReligion[] ={"Muslim","Hindu","Sikh","Christian","Other"}; 
        religion = new JComboBox<>(valReligion);
        religion.setFont(f1);
        religion.setBounds(280, 150, 500, 30);
        religion.setBackground(Color.WHITE);
        religion.setSelectedIndex(-1);
        c.add(religion);

        JLabel categorylbl = new JLabel("Category: ");
        categorylbl.setFont(new Font("Raleway",Font.BOLD,22));
        categorylbl.setBounds(80, 195, 200,30 );
        categorylbl.setForeground(new Color(0,206,209));
        c.add(categorylbl);

        String valCategory[] = {"General", "OBC","SC","ST","Other"};
        category = new JComboBox<>(valCategory);
        category.setFont(f1);
        category.setBounds(280, 200, 500, 30);
        category.setBackground(Color.WHITE);
        category.setSelectedIndex(-1);
        c.add(category);


        JLabel incomelbl = new JLabel("Income: ");
        incomelbl.setFont(new Font("Raleway",Font.BOLD,22));
        incomelbl.setBounds(80, 245, 200,30 );
        incomelbl.setForeground(new Color(0,206,209));
        c.add(incomelbl);

        String valIncome[] = {"Null", "< 1,50,000","< 2,50,000","< 5,0,000","Upto 10,00,000"};
        income = new JComboBox<>(valIncome);
        income.setFont(f1);
        income.setBounds(280, 250, 500, 30);
        income.setBackground(Color.WHITE);
        income.setSelectedIndex(-1);
        c.add(income);

        JLabel educatoinlbl = new JLabel("Educational: ");
        educatoinlbl.setFont(new Font("Raleway",Font.BOLD,22));
        educatoinlbl.setBounds(80, 295, 200,30 );
        educatoinlbl.setForeground(new Color(0,206,209));
        c.add(educatoinlbl);
         
        JLabel qualificationlbl = new JLabel("Qualification: ");
        qualificationlbl.setFont(new Font("Raleway",Font.BOLD,22));
        qualificationlbl.setBounds(80, 325, 200,30 );
        qualificationlbl.setForeground(new Color(0,206,209));
        c.add(qualificationlbl);

        String valEducation[] = {"Non-Graduate", "Graduate","Post-Graduate","Doctrate","Other"};
        education = new JComboBox<>(valEducation);
        education.setFont(f1);
        education.setBounds(280, 315, 500, 30);
        education.setBackground(Color.WHITE);
        education.setSelectedIndex(-1);
        c.add(education);
        
        JLabel occupationlbl = new JLabel("Occuptaion : ");
        occupationlbl.setFont(new Font("Raleway",Font.BOLD,22));
        occupationlbl.setBounds(80, 395, 200,30 );
        occupationlbl.setForeground(new Color(0,206,209));
        c.add(occupationlbl);

        String valOccupation[] = {"Salaried", "Self-Employed","BuisnessMan","Retired","Student","Other"};
        occupation = new JComboBox<>(valOccupation);
        occupation.setFont(f1);
        occupation.setBounds(280, 395, 500, 30);
        occupation.setBackground(Color.WHITE);
        occupation.setSelectedIndex(-1);
        c.add(occupation);

        JLabel pannumber = new JLabel("Pan Number: ");
        pannumber.setFont(new Font("Raleway",Font.BOLD,22));
        pannumber.setBounds(80, 445, 200,30 );
        pannumber.setForeground(new Color(0,206,209));
        c.add(pannumber);

        pannumbertTextField = new JTextField();
        pannumbertTextField.setFont(f1);
        pannumbertTextField.setBounds(280, 450, 500, 30);
        c.add(pannumbertTextField);

        JLabel aadharnumber = new JLabel("Aadhar Number: ");
        aadharnumber.setFont(new Font("Raleway",Font.BOLD,22));
        aadharnumber.setBounds(80, 495, 200,30 );
        aadharnumber.setForeground(new Color(0,206,209));
        c.add(aadharnumber);

        aadharTextField = new JTextField();
        aadharTextField.setFont(f1);
        aadharTextField.setBounds(280, 500, 500, 30);
        c.add(aadharTextField);

        JLabel seniorCitizen = new JLabel("Senior Citizen: ");
        seniorCitizen.setFont(new Font("Raleway",Font.BOLD,22));
        seniorCitizen.setBounds(80, 545, 200,30 );
        seniorCitizen.setForeground(new Color(0,206,209));
        c.add(seniorCitizen);

        syes = new JRadioButton("Yes");
        syes.setBackground(Color.WHITE);
        syes.setBounds(280, 545, 150, 30);
        syes.setFont(f1);
        syes.setForeground(new Color(0,206,209));
        c.add(syes);

        sno = new JRadioButton("No");
        sno.setBackground(Color.WHITE);
        sno.setBounds(450, 545, 150, 30);
        sno.setFont(f1);
        sno.setForeground(new Color(0,206,209));
        c.add(sno);

        seniorButtonGroup = new ButtonGroup();
        seniorButtonGroup.add(syes);
        seniorButtonGroup.add(sno);
        
        JLabel existingAccount = new JLabel("Existing Account: ");
        existingAccount.setFont(new Font("Raleway",Font.BOLD,22));
        existingAccount.setBounds(80, 595, 200,30 );
        existingAccount.setForeground(new Color(0,206,209));
        c.add(existingAccount);

        eyes = new JRadioButton("Yes");
        eyes.setBackground(Color.WHITE);
        eyes.setBounds(280, 595, 150, 30);
        eyes.setFont(f1);
        eyes.setForeground(new Color(0,206,209));
        c.add(eyes);

        eno = new JRadioButton("No");
        eno.setBackground(Color.WHITE);
        eno.setBounds(450, 595, 150, 30);
        eno.setFont(f1);
        eno.setForeground(new Color(0,206,209));
        c.add(eno);

        existingButtonGroup = new ButtonGroup();
        existingButtonGroup.add(eyes);
        existingButtonGroup.add(eno);
        
      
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

        //String formno = ""+random;
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();
        String span = pannumbertTextField.getText();
        String saadhar = aadharTextField.getText();
        String seniorcitizenString = null;
        if(syes.isSelected()){
            seniorcitizenString = "Yes";
        } else if(sno.isSelected()){
            seniorcitizenString = "No";
        }
        String existingAccountString = null;
        if(eyes.isSelected()){
            existingAccountString = "Yes";
        } else if (eno.isSelected()){
            existingAccountString = "No";
        
        }
        try {

            if(religion.getSelectedIndex() == -1){
                JOptionPane.showMessageDialog(null, "Religion is required");
            }
            else if(category.getSelectedIndex() == -1){
                JOptionPane.showMessageDialog(null, "Category is required");
            }
            else if(occupation.getSelectedIndex() == -1){
                JOptionPane.showMessageDialog(null, "Occupation is required");
            }
            else if(education.getSelectedIndex() == -1){
                JOptionPane.showMessageDialog(null, "Educational Qualification is required");
            }
            else if(income.getSelectedIndex() == -1){
                JOptionPane.showMessageDialog(null, "Income is required");
            }
            else if(span.equals("")){
                JOptionPane.showMessageDialog(null, "Pan Number is required");
            }
            else if(saadhar.equals("")){
                JOptionPane.showMessageDialog(null, "Aadhar Number is required");
            }
            else if(seniorButtonGroup.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Senior Citizen is required");
            }
            else if(existingButtonGroup.getSelection() == null){
                JOptionPane.showMessageDialog(null, "Exixting Account is required");
            }
            else {
                //4, execute query
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+seducation+"','"+soccupation+"','"+span+"','"+sincome+"','"+saadhar+"','"+seniorcitizenString+"','"+existingAccountString+"')";
                c.s.executeUpdate(query);


                new SignupThree(formno).setVisible(true);
                setVisible(false);

            }
        } catch (Exception ee){
            ee.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new SignupTwo("");
    }
   
}
