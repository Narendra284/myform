package studentForm;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Form extends Frame implements ActionListener, AdjustmentListener {

    TextField fname, mname, lname, enroll, gmail, city;
    Choice BChoice;
    CheckboxGroup gender;
    Checkbox male, female;
    Checkbox java, python, c, javaScript, html, css;
    Scrollbar sbAge;
    Label ageLabel;
    Button Submit, Clear;

    public Form() {

        setLayout(null);
        setTitle("Student Information");
        setSize(750, 700);
        setBackground(Color.GRAY);

        // First Name
        Label firstNameLabel = new Label("First Name:");
        firstNameLabel.setBounds(30, 50, 120, 25);
        add(firstNameLabel);
        fname = new TextField();
        fname.setBounds(180, 50, 180, 25);
        add(fname);

        // Middle Name
        Label middleNameLabel = new Label("Middle Name:");
        middleNameLabel.setBounds(30, 100, 120, 25);
        add(middleNameLabel);
        mname = new TextField();
        mname.setBounds(180, 100, 180, 25);
        add(mname);

        // Last Name
        Label lastNameLabel = new Label("Last Name:");
        lastNameLabel.setBounds(30, 150, 120, 25);
        add(lastNameLabel);
        lname = new TextField();
        lname.setBounds(180, 150, 180, 25);
        add(lname);

        // Enrollment No
        Label enrollmentLabel = new Label("Enrollment No:");
        enrollmentLabel.setBounds(30, 200, 120, 25);
        add(enrollmentLabel);
        enroll = new TextField();
        enroll.setBounds(180, 200, 180, 25);
        add(enroll);

        // Gmail
        Label gmailLabel = new Label("Mail ID:");
        gmailLabel.setBounds(30, 250, 120, 25);
        add(gmailLabel);
        gmail = new TextField();
        gmail.setBounds(180, 250, 180, 25);
        add(gmail);

        // City
        Label cityLabel = new Label("City:");
        cityLabel.setBounds(30, 300, 120, 25);
        add(cityLabel);
        city = new TextField();
        city.setBounds(180, 300, 180, 25);
        add(city);

        // Age Scrollbar
        Label ageTextLabel = new Label("Select Age:");
        ageTextLabel.setBounds(30, 350, 120, 25);
        add(ageTextLabel);

        sbAge = new Scrollbar(Scrollbar.HORIZONTAL, 18, 1, 18, 100);
        sbAge.setBounds(180, 350, 200, 20);
        sbAge.addAdjustmentListener(this);
        sbAge.setBackground(Color.DARK_GRAY);
        add(sbAge);

        ageLabel = new Label("Age: 18");
        ageLabel.setBounds(400, 350, 100, 25);
        add(ageLabel);

        // Branch
        Label branchLabel = new Label("Branch:");
        branchLabel.setBounds(30, 400, 120, 25);
        add(branchLabel);

        BChoice = new Choice();
        BChoice.add("ECE");
        BChoice.add("CSE");
        BChoice.add("IT");
        BChoice.add("AI/DS");
        BChoice.add("CIVIL");
        BChoice.add("MECHANICAL");
        BChoice.setBounds(180, 400, 180, 25);
        add(BChoice);

        // Gender
        Label genderLabel = new Label("Gender:");
        genderLabel.setBounds(30, 450, 120, 25);
        add(genderLabel);

        gender = new CheckboxGroup();
        male = new Checkbox("MALE", gender, false);
        male.setBounds(180, 450, 70, 25);
        add(male);
        female = new Checkbox("FEMALE", gender, false);
        female.setBounds(260, 450, 90, 25);
        add(female);

        // Programming Languages
        Label progLangLabel = new Label("Programming Languages:");
        progLangLabel.setBounds(30, 500, 160, 25);
        add(progLangLabel);

        java = new Checkbox("JAVA");
        java.setBounds(200, 500, 60, 25);
        add(java);
        python = new Checkbox("PYTHON");
        python.setBounds(270, 500, 80, 25);
        add(python);
        c = new Checkbox("C");
        c.setBounds(360, 500, 40, 25);
        add(c);
        javaScript = new Checkbox("JAVASCRIPT");
        javaScript.setBounds(410, 500, 100, 25);
        add(javaScript);
        html = new Checkbox("HTML");
        html.setBounds(520, 500, 60, 25);
        add(html);
        css = new Checkbox("CSS");
        css.setBounds(580, 500, 60, 25);
        add(css);

        // Submit Button
        Submit = new Button("Submit");
        Submit.setBounds(180, 550, 100, 35);
        Submit.addActionListener(this);
        add(Submit);

        // Clear Button
        Clear = new Button("Clear");
        Clear.setBounds(300, 550, 100, 35);
        Clear.addActionListener(this);
        add(Clear);

       
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

 
    public void adjustmentValueChanged(AdjustmentEvent e) {
        ageLabel.setText("Age: " + sbAge.getValue());
    }

    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Submit) {
            try {
               
                if (fname.getText().isEmpty() || mname.getText().isEmpty() || lname.getText().isEmpty() ||
                        enroll.getText().isEmpty() || gmail.getText().isEmpty() || city.getText().isEmpty() ||
                        gender.getSelectedCheckbox() == null) {
                        System.out.println("Enter all Fields...");
                        }
                    
                   
                
                String lang = "";
                if (java.getState()) lang += "Java ";
                if (python.getState()) lang += "Python ";
                if (c.getState()) lang += "C ";
                if (javaScript.getState()) lang += "JavaScript ";
                if (html.getState()) lang += "HTML ";
                if (css.getState()) lang += "CSS ";

                String genderVal = gender.getSelectedCheckbox().getLabel();

                
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/studentdb", "root", "root");

                String sql = "INSERT INTO students " +
                        "(fname, mname, lname, enrollment, gmail, city, age, branch, gender, programming_languages) " +
                        "VALUES (?,?,?,?,?,?,?,?,?,?)";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, fname.getText());
                pst.setString(2, mname.getText());
                pst.setString(3, lname.getText());
                pst.setString(4, enroll.getText());
                pst.setString(5, gmail.getText());
                pst.setString(6, city.getText());
                pst.setInt(7, sbAge.getValue());
                pst.setString(8, BChoice.getSelectedItem());
                pst.setString(9, genderVal);
                pst.setString(10, lang);

                pst.executeUpdate();
                con.close();

                
                System.out.println("Data entered successfully!!.....");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == Clear) {
            // Clear all fields
            fname.setText("");
            mname.setText("");
            lname.setText("");
            enroll.setText("");
            gmail.setText("");
            city.setText("");
            sbAge.setValue(18);
            ageLabel.setText("Age: 18");
            BChoice.select(0);
            gender.setSelectedCheckbox(null);
            java.setState(false);
            python.setState(false);
            c.setState(false);
            javaScript.setState(false);
            html.setState(false);
            css.setState(false);
        }
    }

    public static void main(String[] args) {
        new Form();
    }
}
