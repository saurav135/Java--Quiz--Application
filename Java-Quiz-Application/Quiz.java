import java.awt.event.*;
import javax.swing.*;

public class Quiz extends JFrame implements ActionListener {

    String questions[][] = {
            {"Which language is platform independent?", "Java", "C", "Python", "C++"},
            {"Which company developed Java?", "Sun Microsystems", "Google", "Microsoft", "Apple"},
            {"Java is ?", "Object Oriented", "Procedure Oriented", "None", "Both"},
            {"Which keyword is used for inheritance?", "extends", "implements", "inherit", "super"},
            {"Which package contains Scanner?", "java.util", "java.io", "java.net", "java.awt"},
            {"JVM stands for?", "Java Virtual Machine", "Java Variable Machine", "Joint VM", "None"},
            {"Which method starts thread?", "start()", "run()", "begin()", "init()"},
            {"Which loop executes at least once?", "do while", "for", "while", "none"},
            {"Array index starts from?", "0", "1", "-1", "2"},
            {"Java file extension?", ".java", ".class", ".jar", ".jsp"}
    };

    String answers[][] = {
            {"Java"},
            {"Sun Microsystems"},
            {"Object Oriented"},
            {"extends"},
            {"java.util"},
            {"Java Virtual Machine"},
            {"start()"},
            {"do while"},
            {"0"},
            {".java"}
    };

    JLabel qno, question;
    JRadioButton opt1,opt2,opt3,opt4;
    ButtonGroup group;
    JButton next, submit;

    int count = 0;
    int score = 0;

    Quiz(String name) {

        setLayout(null);

        qno = new JLabel();
        qno.setBounds(50,40,50,30);
        add(qno);

        question = new JLabel();
        question.setBounds(100,40,600,30);
        add(question);

        opt1 = new JRadioButton();
        opt1.setBounds(100,100,300,30);
        add(opt1);

        opt2 = new JRadioButton();
        opt2.setBounds(100,150,300,30);
        add(opt2);

        opt3 = new JRadioButton();
        opt3.setBounds(100,200,300,30);
        add(opt3);

        opt4 = new JRadioButton();
        opt4.setBounds(100,250,300,30);
        add(opt4);

        group = new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        next = new JButton("Next");
        next.setBounds(200,350,100,30);
        next.addActionListener(this);
        add(next);

        submit = new JButton("Submit");
        submit.setBounds(350,350,100,30);
        submit.addActionListener(this);
        submit.setEnabled(false);
        add(submit);

        start(count);

        setSize(800,500);
        setLocation(300,150);
        setVisible(true);
    }

    public void start(int count) {

        qno.setText("" + (count + 1));
        question.setText(questions[count][0]);

        opt1.setText(questions[count][1]);
        opt2.setText(questions[count][2]);
        opt3.setText(questions[count][3]);
        opt4.setText(questions[count][4]);

        group.clearSelection();
    }

    public void actionPerformed(ActionEvent ae) {

        String selected = "";

        if(opt1.isSelected()) selected = opt1.getText();
        if(opt2.isSelected()) selected = opt2.getText();
        if(opt3.isSelected()) selected = opt3.getText();
        if(opt4.isSelected()) selected = opt4.getText();

        if(selected.equals(answers[count][0])) {
            score += 10;
        }

        if(ae.getSource() == next) {

            count++;

            if(count == 9) {
                next.setEnabled(false);
                submit.setEnabled(true);
            }

            if(count < 10) {
                start(count);
            }
        }

        if(ae.getSource() == submit) {
            setVisible(false);
            new Score(score);
        }
    }
}
