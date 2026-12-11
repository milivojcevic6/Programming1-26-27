import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    // GUI - Graphical User Interface
    // We first need a window/frame
    // awt, swing
    static void main(String[] args) {
        JFrame frame = new JFrame("My first GUI");
        //frame.setTitle("My first GUI");
        // change size
        frame.setSize(700,700);
        // set what happens when X is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add components to the frame
        JButton upperMenu = new JButton("Upper menu");
        // Frame has BorderLayout
        // Center, East, West, North, South
        //upperMenu.addActionListener((e) -> System.out.println("Menu is open!"));
        frame.add(upperMenu, BorderLayout.NORTH);

        JCheckBox checkBox = new JCheckBox("Check Box");
        checkBox.setBackground(Color.GREEN);
        frame.add(checkBox, BorderLayout.SOUTH);

        JRadioButton radioButton = new JRadioButton("Radio Button");
        radioButton.setBackground(Color.BLUE);
        radioButton.setForeground(Color.WHITE);
        frame.add(radioButton, BorderLayout.WEST);

        JTextArea area = new JTextArea("Write here!");
        area.setBackground(new Color(206, 236, 196));
        area.setPreferredSize(new Dimension(100,300));
        area.setLineWrap(true);
        frame.add(area, BorderLayout.EAST);

        // JPanel - container that can hold multiple components
        JPanel center = new JPanel();
        center.setBackground(new Color(0xF6F7C7));
        frame.add(center);

        // create a submit form
        JLabel label = new JLabel("Insert text: ");
        //frame.add(label, BorderLayout.EAST);
        center.add(label);
        JTextField field = new JTextField(15);
        center.add(field);
        JButton submit = new JButton("Submit");
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
//                System.out.println("CLICKED");
                String text = field.getText();
                JOptionPane.showMessageDialog(frame, "You entered: " + text);
                System.out.println(text);

            }
        });
        submit.setBackground(Color.cyan);
        center.add(submit);

        // JOptionPane - popup messages



        // we need to make frame visible
        // this needs to be the last line on Mac
        frame.setVisible(true);

        JOptionPane.showMessageDialog(null, "Info!", "Title Info", JOptionPane.INFORMATION_MESSAGE);

        String name = JOptionPane.showInputDialog(frame, "Enter your name:", "Name", JOptionPane.QUESTION_MESSAGE);
        System.out.println(name);
        if(!name.isEmpty()) area.setText("Welcome, " + name);

        int a = JOptionPane.showConfirmDialog(null, "asfa");
        System.out.println(a);

        //while (true) JOptionPane.showMessageDialog(null, "YOU HAVE A VIRUS!!!","TROJAN", JOptionPane.WARNING_MESSAGE);
    }
}
