package employee.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice choiceEMPID;
    JButton delete , back;

    RemoveEmployee(){

        JLabel label = new JLabel("employee ID");
        label.setBounds(50,50,100,30);
        label.setFont(new Font("Tahoma",Font.BOLD,15));
        add(label);

        choiceEMPID = new Choice();
        choiceEMPID.setBounds(200,50,150,30);
        add(choiceEMPID);

        try {
            Coon c= new Coon();
            ResultSet resultSet = c.statement.executeQuery("select  * from  employee");
            while (resultSet.next()){
                choiceEMPID.add(resultSet.getString("empid"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel labelName = new JLabel("name");
        labelName.setBounds(50,100,100,30);
        labelName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelName);

        JLabel textName = new JLabel();
        textName.setBounds(200,100,100,30);
        add(textName);

        JLabel labalPhone = new JLabel("phone");
        labalPhone.setBounds(50,150,100,30);
        labalPhone.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labalPhone);

        JLabel textphone = new JLabel();
        textphone.setBounds(200,150,100,30);
        add(textphone);

        JLabel labalemail = new JLabel("email");
        labalemail.setBounds(50,200,100,30);
        labalemail.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labalemail);

        JLabel textemail = new JLabel();
        textemail.setBounds(200,200,100,30);
        add(textemail);

        try {
            Coon c= new Coon();
            ResultSet resultSet = c.statement.executeQuery("select  * from  employee where empid= '"+choiceEMPID.getSelectedItem()+"'");
            while (resultSet.next()){
                textName.setText(resultSet.getString("name"));
                textphone.setText(resultSet.getString("phone"));
                textemail.setText(resultSet.getString("email"));
            }

        }catch (Exception E){
            E.printStackTrace();
        }

        delete = new JButton("Delete");
        delete.setBounds(220,300,100,30);
        delete.setBackground(Color.black);
        delete.setForeground(Color.white);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(80,300,100,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(700,80,200,200);
        add(img);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/rback.png"));
        Image i22 = i11.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel image = new JLabel(i33);
        image.setBounds(0,0,1120,630);
        add(image);

        setSize(1000,400);
        setLocation(180,150);
        setLayout(null);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if (e.getSource() == delete){
                try {
                    Coon c= new Coon();
                    String query = "delete from employee where empid '"+choiceEMPID.getSelectedItem()+"'";
                    c.statement.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"employee deleted sucessfully");
                    setVisible(false);
                    new Main_Class();



                }catch (Exception E){
                    E.printStackTrace();
                }
            }else {
                setVisible(false);
            }
    }

    static void main(String[] args) {
         new RemoveEmployee();
    }
}
