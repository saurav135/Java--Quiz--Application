import java.awt.*;
import javax.swing.*;

public class Score extends JFrame {

    Score(int score) {

        setLayout(null);

        JLabel heading = new JLabel("Thank You");
        heading.setBounds(250,100,300,40);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        add(heading);

        JLabel result = new JLabel("Your Score is " + score);
        result.setBounds(250,200,300,40);
        result.setFont(new Font("Arial", Font.BOLD, 25));
        add(result);

        setSize(800,500);
        setLocation(300,150);
        setVisible(true);
    }
}
