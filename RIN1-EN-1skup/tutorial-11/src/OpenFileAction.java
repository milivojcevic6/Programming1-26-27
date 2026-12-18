import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class OpenFileAction implements ActionListener {
    // fields
    Notepad notepad;
    // constructor
    public OpenFileAction(Notepad notepad) {
        this.notepad = notepad;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String fileName = JOptionPane.showInputDialog(notepad, "Eneter file name (e.g. notes.txt):");
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(notepad,"File name must end with .txt","Open", JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(notepad, "Enter file name (e.g. notes.txt):");
            if (fileName == null) return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            notepad.textArea.setText(""); // clean textArea before pasting new text
            String line = "";

            while ((line = reader.readLine()) != null){
                notepad.textArea.setText(notepad.textArea.getText() + line + "\n");
            }
        }catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(notepad, "File not found: " + fileName, "Error", JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(notepad, "Could not read file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // more complex
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
//        int option = fileChooser.showOpenDialog(notepad);
//
//        if (option == JFileChooser.APPROVE_OPTION) {
//            File file = fileChooser.getSelectedFile();
//            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
//                StringBuilder content = new StringBuilder();
//                String line;
//                while ((line = reader.readLine()) != null) {
//                    content.append(line).append("\n");
//                }
//                notepad.textArea.setText(content.toString());
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(
//                        notepad, "Could not open file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
    }
}
