import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SaveFileOption implements ActionListener {
    JTextArea textArea;

    public SaveFileOption(JTextArea textArea) {
        this.textArea = textArea;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        // simpler
        String filename = JOptionPane.showInputDialog(textArea,
                "Enter file name (e.g. notes.txt):");

        // if user presses x or cancel do nothing
        if(filename == null){
            return;
        }

        // check if file ends with txt
        while (!filename.endsWith(".txt")){
            JOptionPane.showMessageDialog(textArea,
                    "File name must end with .txt",
                    "Save",
                    JOptionPane.WARNING_MESSAGE
            );

            filename = JOptionPane.showInputDialog(textArea,
                    "Enter file name (e.g. notes.txt):");

            // if user presses x or cancel do nothing
            if(filename == null){
                return;
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))){
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(textArea,
                    "File saved to " + filename,
                    "Save",
                    JOptionPane.INFORMATION_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not save the file. Exception: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

    }
}
