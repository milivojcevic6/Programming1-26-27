import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    // GUI - Graphical User Interface
    // awt, Swing

    static void main(String[] args) {
        // We need frame/window
        // It has BorderLayout (Center, East, West, North, South)
        JFrame frame = new JFrame();
        frame.setTitle("First GUI");
        // by default, it is too small almost invisible
        frame.setSize(800, 800);
        // by default, x just hides program, does not close it
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //frame.setResizable(false);

        // JButton - clickable button
        JButton upperMenu = new JButton("Upper Menu");
        frame.add(upperMenu, BorderLayout.NORTH);
//        upperMenu.addActionListener(e -> {
//            System.out.println("You opened a menu!");
//            JOptionPane.showMessageDialog(frame,"You opened a menu!");
//        });

        // Other components
        // JLabel - uneditable text
        // JCheckBox
        // JRadioButton - to choose only one option from the list
        // JTextField - one line text input/editable text
        // JTextArea - multi line -||-

        JCheckBox checkBox = new JCheckBox("Check Box");
        // change background of components
        checkBox.setBackground(Color.BLUE);
        // change text color
        checkBox.setForeground(Color.white);
        frame.add(checkBox, BorderLayout.WEST);

        JRadioButton radioButton = new JRadioButton("Radio Button");
        radioButton.setBackground(new Color(129, 172, 232));
        radioButton.setPreferredSize(new Dimension(100,150));
        frame.add(radioButton, BorderLayout.SOUTH);

        JTextArea area = new JTextArea("Write here!");

        frame.add(area, BorderLayout.EAST);
        // to stop extending width
        area.setPreferredSize(new Dimension(150, 100));
        area.setLineWrap(true); // to prevent overflow
        area.setBackground(new Color(0xF86089));

//        JButton eastButton = new JButton("It overlaps!");
//        frame.add(eastButton,BorderLayout.EAST);

        // JPanel - like invisible container that allow us to add components to it
        // Default layout is FlowLayout

        JPanel center = new JPanel();
        center.setLayout(new FlowLayout()); // even without setting it,
        // it would be FlowLayout by default
        center.setBackground(Color.LIGHT_GRAY);

        // add a Label
        JLabel label = new JLabel("Enter text:");
        center.add(label);

        JTextField field = new JTextField(15);
        center.add(field);

        JButton submit = new JButton("Submit");
        submit.setBackground(Color.GREEN);
        center.add(submit);

        // Add action listener to make button do something based on event (some state change in th eprogram)
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = field.getText(); // get text from a text field
                JOptionPane.showMessageDialog(frame, "You entered: " + text);
            }
        });

        // JOptionPane - popup window that allows us to get input, show message, warning...
        JOptionPane.showMessageDialog(frame, "Hello!", "Info", JOptionPane.INFORMATION_MESSAGE);

        String name = JOptionPane.showInputDialog(frame, "Enter your name: ", "Name", JOptionPane.QUESTION_MESSAGE);
        System.out.println(name);
        // check if name is empty
        if(!name.isEmpty()) area.setText("Welcome "+ name);

        // add panel to the center of frame
        frame.add(center);

        // frame not visible by default
        // On Mac it needs to be last, on other OS it can be anywhere
        frame.setVisible(true);
        //while (true) JOptionPane.showMessageDialog(frame, "You have a VIRUS!!!","VIRUS", JOptionPane.WARNING_MESSAGE); // PRANK
    }
}
