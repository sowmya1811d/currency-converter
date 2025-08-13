
import javax.swing.*;
import java.awt.event.*;

public class RadioButtonDemo {

    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("JRadioButton Demo");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Label
        JLabel label = new JLabel("Please choose your favorite language:");
        label.setBounds(20, 10, 250, 20);
        frame.add(label);

        // Create radio buttons
        JRadioButton javaBtn = new JRadioButton("Java");
        javaBtn.setBounds(40, 40, 100, 20);
        JRadioButton aspBtn = new JRadioButton("ASP.Net");
        aspBtn.setBounds(40, 70, 100, 20);
        JRadioButton sqlBtn = new JRadioButton("SQL");
        sqlBtn.setBounds(40, 100, 100, 20);

        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(javaBtn);
        group.add(aspBtn);
        group.add(sqlBtn);

        // Add radio buttons to frame
        frame.add(javaBtn);
        frame.add(aspBtn);
        frame.add(sqlBtn);

        // Add action listeners
        javaBtn.addActionListener(e
                -> JOptionPane.showMessageDialog(frame, "The Java option has been selected", "Message", JOptionPane.INFORMATION_MESSAGE)
        );

        aspBtn.addActionListener(e
                -> JOptionPane.showMessageDialog(frame, "The ASP.Net option has been selected", "Message", JOptionPane.INFORMATION_MESSAGE)
        );

        sqlBtn.addActionListener(e
                -> JOptionPane.showMessageDialog(frame, "The SQL option has been selected", "Message", JOptionPane.INFORMATION_MESSAGE)
        );

        // Show the frame
        frame.setVisible(true);
    }
}
