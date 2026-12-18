import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class SaveFileAction implements ActionListener {
    // fields
    Notepad notepad;
    // constructor
    public SaveFileAction(Notepad notepad) {
        this.notepad = notepad;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String fileName = JOptionPane.showInputDialog(notepad, "Eneter file name (e.g. notes.txt):");
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(notepad,"File name must end with .txt","Save", JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(notepad, "Eneter file name (e.g. notes.txt):");
            if (fileName == null) return;
        }


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            writer.write(notepad.textArea.getText());
            /// writeLine()
            // writer.append()
            JOptionPane.showMessageDialog(notepad,"Saved to " + fileName);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(notepad, "Could not save file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }


        // More complex
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
//        int option = fileChooser.showSaveDialog(notepad);
//
//        if (option == JFileChooser.APPROVE_OPTION) {
//            File file = fileChooser.getSelectedFile();
//            if (!file.getName().endsWith(".txt")) {
//                file = new File(file.getAbsolutePath() + ".txt");
//            }
//
//            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
//                writer.write(notepad.textArea.getText());
//                JOptionPane.showMessageDialog(notepad, "Saved to " + file.getName());
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(
//                        notepad, "Could not save file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
}
