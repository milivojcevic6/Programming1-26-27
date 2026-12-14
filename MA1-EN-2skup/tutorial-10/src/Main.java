import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    // GUI - Graphical User Interface
    static void main(String[] args) {
        // Frame - BorderLayout (5 positions - CENTER, NORTH, SOUTH, EAST, WEST
        // swing and awt
        JFrame frame = new JFrame("My first GUI");
//        frame.setTitle("My first GUI");
        frame.setSize(700,700);
        //frame.setResizable(false);

        // set what happens when we press X
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JButton - button in Swing
        JButton upperMenu = new JButton("Menu");
        frame.add(upperMenu, BorderLayout.NORTH);

        // JCheckBox
        JCheckBox checkBox = new JCheckBox("Check Box");
        frame.add(checkBox, BorderLayout.SOUTH);
        checkBox.setBackground(Color.cyan);
        checkBox.setPreferredSize(new Dimension(300, 300));

        // JRadioButton
        JRadioButton radio = new JRadioButton("Radio Button");
        frame.add(radio, BorderLayout.WEST);
        radio.setBackground(Color.green);
        // change font color
        radio.setForeground(Color.red);
        // JTextArea
        JTextArea area = new JTextArea("Write here!");
        frame.add(area, BorderLayout.EAST);
        area.setPreferredSize(new Dimension(100,100));
        area.setLineWrap(true); // prevent overflow

        // JPanel - container that can hold many components
        // FlowLayout
        JPanel center = new JPanel();
        center.setBackground(Color.lightGray);
        frame.add(center);

        JLabel label = new JLabel("Insert text:");
        center.add(label);

        JTextField field = new JTextField(15);
        center.add(field);

        JButton submit = new JButton("Submit");
        submit.setBackground(new Color(0x7474FF));
        submit.setForeground(new Color(237, 178, 166));
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String text = field.getText();
                // popup window
                if(!text.isEmpty()) JOptionPane.showMessageDialog(center, "You entered: " + text);
            }
        });

        center.add(submit);


        // by default frame is not visible
        // this line needs to be last on Mac
        frame.setVisible(true);

        JOptionPane.showMessageDialog(frame, "Hello!","Info", JOptionPane.INFORMATION_MESSAGE);
       String name = JOptionPane.showInputDialog(frame, "Enter your name: ", "First name", JOptionPane.QUESTION_MESSAGE);
       if(!name.isEmpty()){
           area.setText("Welcome, " + name);
       }

       int choice = JOptionPane.showConfirmDialog(null, "Select something!","Confirm", JOptionPane.YES_NO_CANCEL_OPTION);

//       while (true){
//           JOptionPane.showMessageDialog(null, "YOU HAVE A VIRUS!!!", "SCARY VIRUS",JOptionPane.WARNING_MESSAGE);
//       }
    }
}
