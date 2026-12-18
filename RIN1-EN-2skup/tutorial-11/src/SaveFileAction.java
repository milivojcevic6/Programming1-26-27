import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class SaveFileAction implements ActionListener {
    Notepad notepad;
    public SaveFileAction(Notepad notepad) {
        this.notepad = notepad;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        // simpler version
        String fileName = JOptionPane.showInputDialog(notepad,
                "Enter file name (e.g. save.txt)");

        if(fileName == null){
            return; // user clicked cancel
        }

        while (!fileName.endsWith(".txt")) {
            JOptionPane.showMessageDialog(notepad,
                    "File name needs to end with .txt",
                    "Save",
                    JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(notepad,
                    "Enter file name (e.g. save.txt)");
            if (fileName == null) {
                return;
            }
        }

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            String text = notepad.textArea.getText();
            System.out.println(text);
            writer.write(text);
            JOptionPane.showMessageDialog(notepad,
                    "Saved to " + fileName);
        }catch (IOException e){
            JOptionPane.showMessageDialog(notepad,
                    "Could not save the file. "+ e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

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
    }
}
