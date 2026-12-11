import javax.swing.*;
import java.awt.*;
import java.awt.desktop.AppReopenedEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    // GUI - Graphical User Interface
    static void main(String[] args) throws Exception {
        // On mac colors wont work properly if you dont have this
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        // awt, Swing
        // we need some kind of  window
        JFrame frame = new JFrame("My First GUI");
        //frame.setTitle("My First GUI");

        // set size
        frame.setSize(700,700);

        // set what happens when x is clicked
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setResizable(false);

        // JButton - clickable button
        JButton button = new JButton("Upper Menu");
        // change bg color
        button.setBackground(Color.GREEN);
        // change text color
        button.setForeground(Color.blue);
        frame.add(button, BorderLayout.NORTH);
        // JLabel - text that is not editable
        // JCheckBox
        // JRadioButton - radio button
        // JTextField - single line text input
        // JTextArea - multi line text input
        JCheckBox checkBox = new JCheckBox("Check Box");
        frame.add(checkBox, BorderLayout.SOUTH);
        checkBox.setBackground(Color.cyan);
        checkBox.setPreferredSize(new Dimension(100,100));

        JRadioButton radioButton = new JRadioButton("Radio Button");
        frame.add(radioButton, BorderLayout.EAST);
        radioButton.setBackground(Color.red);

        JTextArea area = new JTextArea("Write here!");
        area.setBackground(Color.lightGray);
        area.setPreferredSize(new Dimension(150, 100));
        area.setLineWrap(true);
        frame.add(area, BorderLayout.WEST);

        // JPanel - container/box that can hold more than 1 component
        JPanel center = new JPanel();
        center.setBackground(new Color(0xC5CEF8));
        frame.add(center);

        JLabel label = new JLabel("Enter text: ");
        center.add(label);

        JTextField inputField = new JTextField(10);
        center.add(inputField);

        JButton submit = new JButton("Submit");
        center.add(submit);
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = inputField.getText();
                System.out.println(text);
                // pop-up window
                if(!text.isEmpty()) JOptionPane.showMessageDialog(frame, "You entered: " + text);
            }
        });

        JOptionPane.showMessageDialog(frame, "Hello!","Some info",JOptionPane.INFORMATION_MESSAGE);
        String name = JOptionPane.showInputDialog(frame, "Enter your name","First Name", JOptionPane.QUESTION_MESSAGE);
        if(!name.isEmpty()) area.setText("Welcome, " + name + "!");



        // make a frame visible
        // this line need to be the last
        frame.setVisible(true);
//        while (true){
//            JOptionPane.showMessageDialog(frame, "YOU HAVE A VIRUS!!!","VIRUS !!!!!!", JOptionPane.WARNING_MESSAGE);
//        } // prank not useful
    }


}
