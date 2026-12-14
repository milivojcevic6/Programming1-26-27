import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static void main(String[] args) throws Exception{
        // ONLY FOR MAC USERS
        //UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());

        // GUI - Graphical User Interface
        // Swing and awt
        // FRAME - window in Java
        JFrame frame = new JFrame("My first GUI");
        //frame.setTitle("My first GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,800);

        // JButton
        JButton upperMenu = new JButton("Menu");
        frame.add(upperMenu, BorderLayout.NORTH);

        // JTextArea
        JTextArea area = new JTextArea("Write here!");
        area.setPreferredSize(new Dimension(150,0));
        area.setLineWrap(true);
        frame.add(area, BorderLayout.WEST);

        // JCheckBox
        JCheckBox checkBox = new JCheckBox("I agree to Terms and Conditions");
        checkBox.setBackground(Color.yellow);
        checkBox.setPreferredSize(new Dimension(0,200));
        frame.add(checkBox, BorderLayout.SOUTH);

        // JRadioButton
        JRadioButton radio = new JRadioButton("Radio Button");
        radio.setBackground(Color.black);
        radio.setForeground(Color.white);
        frame.add(radio, BorderLayout.EAST);

        // JPanel - container that can hold many components
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.cyan);
        frame.add(centerPanel);

        JLabel label = new JLabel("Insert some text: ");
        centerPanel.add(label);

        JTextField field = new JTextField(15);
        centerPanel.add(field);

        JButton submit = new JButton("Submit");
        submit.setBackground(new Color(0x4fe878));
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String text = field.getText();
                // popup window
                if(text.isEmpty()) return;
                JOptionPane.showMessageDialog(checkBox, "You entered: " + text);
            }
        });
        centerPanel.add(submit);

        // by default frame is not visible
        // on Mac this must be last line
        frame.setVisible(true);

        String name = JOptionPane.showInputDialog(frame, "Enter your name: ", "First name", JOptionPane.QUESTION_MESSAGE);
        System.out.println(name);
        if(!name.isEmpty()) area.setText("Welcome, " + name);

        int choice = JOptionPane.showConfirmDialog(null, "Choose something:", "Choice", JOptionPane.YES_NO_CANCEL_OPTION);
        System.out.println(choice);

        // prank
        //while (true) JOptionPane.showMessageDialog(null, "You HaVE A ViRuSSS in YOur PC","TROJAN", JOptionPane.WARNING_MESSAGE);
    }
}
