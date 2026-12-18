import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Notepad extends JFrame{
    // fields
    JTextArea textArea;
    JLabel wordCount, charCount;
    public Notepad(){
        //JFrame frame = new JFrame();
        setTitle("Notepad 2.0");
        setBounds(600,200,800,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Text area in center
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 32));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setCaretColor(new Color(0xFC0202));
        textArea.setSelectionColor(new Color(0xEE394A));

        textArea.addCaretListener(e -> updateTextStats());

        // BOTTOM PANEL - stats
        JPanel statsPanel = new JPanel(new FlowLayout());
        wordCount = new JLabel("Words: 0");
        JLabel separator = new JLabel(" | ");
        charCount = new JLabel("Characters: 0");

        statsPanel.add(wordCount);
        statsPanel.add(separator);
        statsPanel.add(charCount);

        add(statsPanel, BorderLayout.SOUTH);

        // TOP PANEL
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JLabel findLabel = new JLabel("Find");
        JTextField findField = new JTextField(10);
        JButton findButton = new JButton("Find");

        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String findText = findField.getText();

                if(!findText.isEmpty()){
                    String text = textArea.getText();
                    int startPosition = textArea.getSelectionEnd();

                    int index = text.indexOf(findText, startPosition);

                    // wrap around and start from beginning if string not found
                    if(index < 0){
                        index = text.indexOf(findText, 0);
                    }

                    if(index >= 0){
                        textArea.requestFocusInWindow();
                        textArea.select(index, index + findText.length());
                    }else {
                        JOptionPane.showMessageDialog(textArea, "String not found: " + findText);
                    }
                }
            }
        });

        topPanel.add(findLabel);
        topPanel.add(findField);
        topPanel.add(findButton);

        add(topPanel, BorderLayout.NORTH);

        // create scroll pane
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        // MENU
        JMenuBar menuBar = new JMenuBar();

        JMenu file = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");

        newItem.addActionListener(e -> {
            dispose();
            new Notepad();
        });

        exit.addActionListener(e -> System.exit(0));

        save.addActionListener(e -> saveFile());

        open.addActionListener(e -> openFile());

        file.add(newItem);
        file.add(save);
        file.add(open);
        file.add(exit);

        // VIEW MENU
        JMenu view = new JMenu("View");
        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clearText = new JMenuItem("Clear All");
        JMenuItem changeColor = new JMenuItem("Text Color");

        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clearText);
        view.add(changeColor);

        zoomIn.addActionListener(e -> adjustTextSize(5));
        zoomOut.addActionListener(e -> adjustTextSize(-5));


        changeColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(this,
                    "Choose text color",
                    textArea.getForeground());

            if(color != null) textArea.setForeground(color);
        });

        clearText.addActionListener(e -> textArea.setText(""));

        menuBar.add(file);
        menuBar.add(view);

        setJMenuBar(menuBar);
        // put last on Mac
        setVisible(true);
    }

    void saveFile() {
        // simple version
        String fileName = JOptionPane.showInputDialog(this,
                "Enter name of the file (e.g. save.txt)");

        if(fileName == null) return; // if user clicked cancel or x

        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(this,
                    "File name needs to end with .txt!",
                    "Save",
                    JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(this,
                    "Enter name of the file (e.g. save.txt)");
            if(fileName == null) return;
        }

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this,"Saved to " + fileName);
        }catch (IOException e){
            JOptionPane.showMessageDialog(this,
                    "Could not save the file, " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        // more complex

//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
//        int option = fileChooser.showSaveDialog(this);
//
//        if (option == JFileChooser.APPROVE_OPTION) {
//            File file = fileChooser.getSelectedFile();
//            if (!file.getName().endsWith(".txt")) {
//                file = new File(file.getAbsolutePath() + ".txt");
//            }
//
//            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
//                writer.write(textArea.getText());
//                JOptionPane.showMessageDialog(this, "Saved to " + file.getName());
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(
//                        this, "Could not save file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }

    }

    void openFile() {
        // simple version
        String fileName = JOptionPane.showInputDialog(this,
                "Enter name of the file (e.g. save.txt)");

        if(fileName == null) return; // if user clicked cancel or x

        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(this,
                    "File name needs to end with .txt!",
                    "Open",
                    JOptionPane.WARNING_MESSAGE);
            fileName = JOptionPane.showInputDialog(this,
                    "Enter name of the file (e.g. save.txt)");
            if(fileName == null) return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            // set textArea text to ""
            textArea.setText("");

            String line;
            String fullText = "";
            while ((line = reader.readLine()) != null){
                fullText += line + "\n";
            }

            textArea.setText(fullText);



        }catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(this,
                    "File "+fileName+" does not exist!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(this,
                    "Could not open the file, " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        // more complex

//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files (*.txt)", "txt"));
//        int option = fileChooser.showOpenDialog(this);
//
//        if (option == JFileChooser.APPROVE_OPTION) {
//            File file = fileChooser.getSelectedFile();
//            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
//                StringBuilder content = new StringBuilder();
//                String line;
//                while ((line = reader.readLine()) != null) {
//                    content.append(line).append("\n");
//                }
//                textArea.setText(content.toString());
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(
//                        this, "Could not open file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
    }

    void updateTextStats(){
        // get text
        String text = textArea.getText();
        String trimmed = text.trim();
        // words
        int words = trimmed.split("\\s+").length;
        if(trimmed.isEmpty()){
            words = 0;
        }
        wordCount.setText("Words: " + words);

        // chars count should ignore spaces
        String noSpaces = text.replace(" ","").replace("\n","").replace("\t","");
        charCount.setText("Characters: " + noSpaces.length());
    }


    void adjustTextSize(int delta){
        Font font = textArea.getFont();

        int size = font.getSize() + delta;

        size = Math.max(16, size);
        size = Math.min(60, size);


        textArea.setFont(new Font(font.getName(),font.getStyle(),size));
    }
}
