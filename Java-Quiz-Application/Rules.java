import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener {

    String name;
    JButton start, back;

    Rules(String name) {

        this.name = name;

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Welcome " + name);
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        add(heading);

        JTextArea rulesArea = new JTextArea();
        rulesArea.setText(
                "1. Total 10 Questions\n" +
                "2. Each Question carries 10 marks\n" +
                "3. No Negative Marking\n" +
                "4. Read carefully before answering\n" +
                "5. Click Submit after completion"
        );
        rulesArea.setBounds(50, 80, 600, 150);
        rulesArea.setEditable(false);
        add(rulesArea);

        start = new JButton("Start");
        start.setBounds(200, 300, 100, 30);
        start.addActionListener(this);
        add(start);

        back = new JButton("Back");
        back.setBounds(350, 300, 100, 30);
        back.addActionListener(this);
        add(back);

        setSize(800, 500);
        setLocation(300, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if(ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }
}