import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static void main(String[] args) throws Exception{
        // ON MAC ONLY TO MAKE IS SAME AS OTHER OS
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        // GUI - Graphical User Interface
        // swing and awt

        // BorderLayout - 5 positions (center, north, east, west, south)
        JFrame frame = new JFrame("My first GUI");
        //frame.setTitle("Title");
        // change default size
        frame.setSize(800,800);
        // what happens when X is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JButton - button component in Swing
        JButton upperMenu = new JButton("Menu");
        // add button to the frame
        frame.add(upperMenu, BorderLayout.NORTH);


        // JCheckBox
        JCheckBox checkBox = new JCheckBox("CheckBox");
        checkBox.setBackground(Color.blue);
        //color of the text
        checkBox.setForeground(Color.white);
        frame.add(checkBox, BorderLayout.WEST);

        // JRadioButton
        JRadioButton radio = new JRadioButton("RadioButton");
        radio.setBackground(Color.green);
        // change hight
        radio.setPreferredSize(new Dimension(200,200));
        frame.add(radio, BorderLayout.SOUTH);

        // text area
        JTextArea area = new JTextArea("Write here!");
        area.setPreferredSize(new Dimension(200,100));
        area.setLineWrap(true);
        frame.add(area, BorderLayout.EAST);

        // JPanel - container that can store more components inside
        // FlowLayout
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.yellow);

        // JLabel - text label; we cant write to it
        JLabel label = new JLabel("Insert text:");
        centerPanel.add(label);

        JTextField field = new JTextField(15);
        centerPanel.add(field);

        JButton submit = new JButton("Submit");
        submit.setBackground(Color.red);
        // add action listener to the button to make take some action
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //System.out.println("Clicked!");
                String text = field.getText();
                // popup window
                if(text.isEmpty()) return;
                JOptionPane.showMessageDialog(centerPanel, "You entered: " + text);
            }
        });




        centerPanel.add(submit);

        frame.add(centerPanel);

        // frame is not visible by default
        // This needs to be last thing on Mac
        frame.setVisible(true);

        // JOptionPane - you can use it to provide instructions, show warnings, get input...
        String name = JOptionPane.showInputDialog(null, "Enter your name", "Name",JOptionPane.QUESTION_MESSAGE);
        //System.out.println(name);
        if(!name.isEmpty()) area.setText("Welcome, " + name);

        int choice = JOptionPane.showConfirmDialog(checkBox, "Choose one option","Select",JOptionPane.YES_NO_CANCEL_OPTION);
        System.out.println(choice);

        //
        // while (true) JOptionPane.showMessageDialog(null, "You have a VIRUS!!!", "SCARY VIRUS", JOptionPane.WARNING_MESSAGE);
    }
}
