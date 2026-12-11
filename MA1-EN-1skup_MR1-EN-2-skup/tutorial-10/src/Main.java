import javax.swing.*;
import javax.swing.plaf.BorderUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static void main(String[] args) {
        // GUI - Graphical User Interface
        // libraries: awt, swing
        // first we need a window/frame

        JFrame frame = new JFrame();
        frame.setTitle("My first GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // add button
        JButton menu = new JButton("Menu");
        frame.add(menu, BorderLayout.NORTH);

        JCheckBox checkBox = new JCheckBox("Check Box");
        checkBox.setBackground(Color.cyan);
        checkBox.setPreferredSize(new Dimension(100,150));
        frame.add(checkBox, BorderLayout.SOUTH);

        JRadioButton radioButton = new JRadioButton("Radio button");
        radioButton.setBackground(Color.darkGray);
        radioButton.setForeground(Color.MAGENTA);
        frame.add(radioButton, BorderLayout.WEST);

        JTextArea area = new JTextArea("Write here!",10,15);
        area.setPreferredSize(new Dimension(100,0));
        area.setLineWrap(true);
        area.setBackground(Color.green);
        frame.add(area, BorderLayout.EAST);

        // JPanel - container that can hold many other components
        JPanel center = new JPanel();
        // default layout is FlowLayout
        center.setBackground(Color.yellow);

        // form submission
        JLabel label = new JLabel("Insert number greater then 7: ");
        center.add(label);
        JTextField field = new JTextField(15);
        center.add(field);
        JButton submit = new JButton("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                //System.out.println("CLICKED!");
                int n = Integer.parseInt(field.getText());
                if(n > 7){
                    JOptionPane.showMessageDialog(frame,n + " is greater than 7, gj!");
                }else{
                    JOptionPane.showMessageDialog(frame,n + " is not greater than 7, not so gj!");
                }
            }
        });

        center.add(submit);
        frame.add(center); //BorderLayout.CENTER is default

        frame.setSize(800,800);
        // by default, it is not visible
        frame.setVisible(true);

        JOptionPane.showMessageDialog(null, "Info","Info Title",JOptionPane
                .INFORMATION_MESSAGE);

        String name = JOptionPane.showInputDialog(center, "Enter your name:","name", JOptionPane.QUESTION_MESSAGE);
        System.out.println(name);
        area.setText("Welcome, "+name);
        int selection = JOptionPane.showConfirmDialog(frame, "Do you agree?");

        // PRANK
        //while (true) JOptionPane.showMessageDialog(null, "You have a VIRUS in your PC!","VIRUS",JOptionPane.WARNING_MESSAGE);


    }
}
