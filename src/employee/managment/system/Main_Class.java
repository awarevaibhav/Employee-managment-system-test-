package employee.managment.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_Class extends JFrame {

    Main_Class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel ing = new JLabel(i3);
        ing.setBounds(0,0,1120,630);
        add(ing);

        JLabel hading = new JLabel("Employee managment system");
        hading.setBounds(340,155,400,40);
        hading.setFont(new Font("Raleway",Font.BOLD,25));
        ing.add(hading);

        JButton add = new JButton("Add employee");
        add.setBounds(335,270,150,40);
        add.setForeground(Color.white);
        add.setBackground(Color.black);
        add.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddEmployee();
                setVisible(false);
            }
        });
        ing.add(add);

        JButton view = new JButton("View employee");
        view.setBounds(565,270,150,40);
        view.setForeground(Color.white);
        view.setBackground(Color.black);
        view.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new View_Employee();
                setVisible(false);
            }
        });
        ing.add(view);

        JButton rem = new JButton("remove employee");
        rem.setBounds(440,370,150,40);
        rem.setForeground(Color.white);
        rem.setBackground(Color.black);
        rem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            new RemoveEmployee();
            }
        });
        ing.add(rem);

        setSize(1000,1000);
        setLocation(250,180);
        setLayout(null);
        setVisible(true);
    }

    static void main(String[] args) {
        new Main_Class();
    }
}
