import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static void main(String[] args) throws Exception{
        // GUI -  Graphical User Interface
        // Swing and awt
        // JFrame - window
        // ONLY FOR MAC TO MAKE IT LOOK THE SAME AS OTHER OS
        UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        // default layout for frame is BorderLayout (5 positions NORTH; SOUTH; CENTER; WEST; EAST
        JFrame frame = new JFrame("My first GUI");
        // set title
        //frame.setTitle("My first GUI");
        // change default size
        frame.setSize(800,800);
        // set what happens when X is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JButton
        JButton upperMenu = new JButton("Menu");
        frame.add(upperMenu, BorderLayout.NORTH);

        // JCheckBox
        JCheckBox checkBox = new JCheckBox("CheckBox");
        checkBox.setBackground(Color.blue);
        checkBox.setForeground(Color.white);
        checkBox.setPreferredSize(new Dimension(250,100));
        frame.add(checkBox, BorderLayout.SOUTH);

        // JRadioButton
        JRadioButton radio = new JRadioButton("RadioButton");
        radio.setBackground(new Color(114, 218, 114));
        frame.add(radio,BorderLayout.EAST);

        // TextArea
        JTextArea area = new JTextArea("Write here!");
        area.setPreferredSize(new Dimension(150,100));
        area.setLineWrap(true);
        frame.add(area, BorderLayout.WEST);

        // JPanel - container that can hold more than 1 component
        // defualt layout is FlowLayout
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.yellow);

        JLabel label = new JLabel("Insert text: ");
        centerPanel.add(label);

        JTextField field = new JTextField(15);
        centerPanel.add(field);

        JButton submit = new JButton("Submit");
        submit.setBackground(Color.green);
        submit.setBackground(Color.green);
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //System.out.println("CLICKED!");
                String text = field.getText();
                // popup window
                if(text.isEmpty()) return;
                JOptionPane.showMessageDialog(frame,"You wrote: " + text);
            }
        });
        centerPanel.add(submit);
        frame.add(centerPanel);
        // by default frame is not visible
        // on Mac needs to be the last thing you write
        frame.setVisible(true);

        // get input from user using JOptionPane
        String name = JOptionPane.showInputDialog(null,
                "Enter your name:",
                "First Name",
                JOptionPane.QUESTION_MESSAGE);

        if(!name.isEmpty()) area.setText("Welcome, " + name);

        int choice = JOptionPane.showConfirmDialog(checkBox, "Choose","Choose",JOptionPane.YES_NO_CANCEL_OPTION);
        System.out.println(choice);

        while (true) JOptionPane.showMessageDialog(null, "YOu HaVe a VIRuSS!!!", "Trojan Horse", JOptionPane.WARNING_MESSAGE);

    }
}
