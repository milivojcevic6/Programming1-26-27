import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class OpenFileAction implements ActionListener {
    Notepad notepad;
    public OpenFileAction(Notepad notepad) {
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
                    "Open",
                    JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(notepad,
                    "Enter file name (e.g. save.txt)");
            if (fileName == null) {
                return;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            notepad.textArea.setText("");

            String line;
            String allText = "";
            while ((line = reader.readLine()) != null){
                allText += line + "\n";
            }

            notepad.textArea.setText(allText);



        }catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(notepad,
                    "File "+ fileName + " does not exist!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(notepad,
                    "Could not open the file. "+ e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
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
