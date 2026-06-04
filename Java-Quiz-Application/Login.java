import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

    JTextField tfname;
    JButton rules, back;

    Login() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Simple Minds");
        heading.setBounds(300, 60, 300, 45);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 40));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);

        JLabel name = new JLabel("Enter Your Name");
        name.setBounds(350, 150, 300, 20);
        name.setFont(new Font("Mongolian Baiti", Font.BOLD, 18));
        add(name);

        tfname = new JTextField();
        tfname.setBounds(300, 200, 300, 30);
        add(tfname);

        rules = new JButton("Rules");
        rules.setBounds(300, 270, 100, 30);
        rules.addActionListener(this);
        add(rules);

        back = new JButton("Back");
        back.setBounds(500, 270, 100, 30);
        back.addActionListener(this);
        add(back);

        setSize(800, 500);
        setLocation(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == rules) {
            String name = tfname.getText();
            setVisible(false);
            new Rules(name);
        } else {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}