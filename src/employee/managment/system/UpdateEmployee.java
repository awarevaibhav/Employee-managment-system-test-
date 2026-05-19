package employee.managment.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import static java.awt.Color.RED;
import static java.awt.Color.white;

public class UpdateEmployee extends JFrame implements ActionListener {
    JTextField teducation,tFName,tAddress,tPhone,tAddhar,tEmail,tSallary,tDesignation;
    JLabel tempid;
    JButton add,back;

    String number;

    UpdateEmployee(String number){

        this.number = number;

        getContentPane().setBackground(new Color(163,255,188));
        JLabel heding = new JLabel("Add employee details");
        heding.setBounds(320,30,500,50);
        heding.setFont(new Font("serif",Font.BOLD,25));
        add(heding);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);

         JLabel tName = new JLabel();
        tName.setBounds(200,150,150,30);
        tName.setBackground(new Color(177,252,179));
        add(tName);

        JLabel fname = new JLabel("Fathers name");
        fname.setBounds(400,150,150,30);
        fname.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(fname);

        tFName = new JTextField();
        tFName.setBounds(600,150,150,30);
        tFName.setBackground(new Color(177,252,179));
        add(tFName);

        JLabel dob = new JLabel("Date of Birth");
        dob.setBounds(50,200,150,30);
        dob.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(dob);

        JLabel tdob = new JLabel();
        tdob.setBounds(200,200,150,30);
        tdob.setFont(new Font("tahoma",Font.BOLD,20));
        add(tdob);


        JLabel salary = new JLabel("Sallary");
        salary.setBounds(50,250,150,30);
        salary.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(salary);

        tSallary = new JTextField();
        tSallary.setBounds(200,250,150,30);
        tSallary.setBackground(new Color(177,252,197));
        add(tSallary);

        JLabel address = new JLabel("Address");
        address.setBounds(400,200,150,30);
        address.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(address);

        tAddress = new JTextField();
        tAddress.setBounds(600,200,150,30);
        tAddress.setBackground(new Color(177,252,179));
        add(tAddress);

        JLabel phone = new JLabel("phone No");
        phone.setBounds(400,250,150,30);
        phone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(phone);

        tPhone = new JTextField();
        tPhone.setBounds(600,250,150,30);
        tPhone.setBackground(new Color(177,252,179));
        add(tPhone);

        JLabel email = new JLabel("Email");
        email.setBounds(50,300,150,30);
        email.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(email);

        tEmail = new JTextField();
        tEmail.setBounds(200,300,150,30);
        tEmail.setBackground(new Color(177,252,179));
        add(tEmail);

        JLabel education = new JLabel(" High education");
        education.setBounds(400,300,150,30);
        education.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(education);

        teducation = new JTextField();
        teducation.setBounds(600,300,150,30);
        teducation.setBackground(new Color(177,252,179));
        add(teducation);

        JLabel addhar = new JLabel("Adhar Number");
        addhar.setBounds(400,350,150,30);
        addhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(addhar);

        JLabel tAddhar = new JLabel();
        tAddhar.setBounds(600,350,150,30);
        tAddhar.setBackground(new Color(177,252,179));
        add(tAddhar);

        JLabel empid = new JLabel("Employee Id");
        empid.setBounds(50,400,150,30);
        empid.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(empid);

        tempid = new JLabel();
        tempid.setBounds(200,400,150,30);
        tempid.setFont(new Font("SAN_SARIF",Font.BOLD,20));
        tempid.setForeground(RED);
        add(tempid);

        JLabel designation = new JLabel("Designation");
        designation.setBounds(50,350,150,30);
        designation.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(designation);

        tDesignation = new JTextField();
        tDesignation.setBounds(200,350,150,30);
        tDesignation.setBackground(new Color(177,252,179));
        add(tDesignation);

        try {
            Coon c= new Coon();
            String query ="select * from employee where empid ='"+number+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                tName.setText(resultSet.getString("name"));
                tFName.setText(resultSet.getString("fname"));
                tdob.setText(resultSet.getString("dob"));
                tAddress.setText(resultSet.getString("address"));
                tSallary.setText(resultSet.getString("sallary"));
                tPhone.setText(resultSet.getString("phone"));
                tEmail.setText(resultSet.getString("Email"));
                teducation.setText(resultSet.getString("education"));
                tAddhar.setText(resultSet.getString("addhar"));
                tempid.setText(resultSet.getString("empid"));
                tDesignation.setText(resultSet.getString("designation"));






            }

        }catch (Exception e){
            e.printStackTrace();
        }

        add = new JButton("update");
        add.setBounds(450,550,150,40);
        add.setBackground(Color.black);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBounds(250,550,150,40);
        back.setBackground(Color.black);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);



        setLayout(null);
        setSize(988,700);
        setLocation(100,20);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String fname = tFName.getText();
            String sallary = tSallary.getText();
            String address =tAddress.getText();
            String phone = tPhone.getText();
            String email = tEmail.getText();
            String education =teducation.getText();
            String designation = tDesignation.getText();

             try {
                 Coon c = new Coon();
                   String query = "update employee set fname ='"+fname+"',sallary = '"+sallary+"',address = '"+address+"',phone = '"+phone+"',email ='"+email+"',education = '"+education+"',designation = '"+designation+"' where empid = '"+number+"'";
                    c.statement.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Detail Upadete successfully");
                    setVisible(false);
                    new Main_Class();
             }catch (Exception E){
                 E.printStackTrace();
             }
        }else {
            setVisible(false);
            new View_Employee();

        }
    }

    static void main(String[] args) {
        new UpdateEmployee("");
    }
}
