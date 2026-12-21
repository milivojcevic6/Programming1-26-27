import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SaveFileOption implements ActionListener {
    JTextArea textArea;


    SaveFileOption(JTextArea area) {
        textArea = area;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        // simpler version
        String filename = JOptionPane.showInputDialog(textArea, "Enter name of the file (e.g. notes.txt):");

        // if user clicked cancel or x
        if (filename == null) {
            return;
        }

        while (!filename.endsWith(".txt")) {
            JOptionPane.showMessageDialog(textArea,
                    "File name must end with .txt",
                    "Save",
                    JOptionPane.WARNING_MESSAGE);
            filename = JOptionPane.showInputDialog(textArea, "Enter name of the file (e.g. notes.txt):");

            // if user clicked cancel or x
            if (filename == null) {
                return;

            }
        }

        // do the writing to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))){
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(textArea,
                    "File save in " + filename,
                    "Save",
                    JOptionPane.INFORMATION_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not saved the file. ERROR: " + e.getMessage(),
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }

    }
}
