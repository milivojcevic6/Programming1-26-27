import javax.management.JMException;
import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.*;
import java.io.*;

public class Notepad extends JFrame{
    // fields
    JTextArea textArea;
    JLabel wordsCount, charsCount;
    // constructor
    public Notepad(){
        //JFrame frame = new JFrame();
        setTitle("Notepad DIY");
        // setSize()
        setBounds(600,200,800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 30));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setCaretColor(new Color(0xFB9100));
        textArea.setSelectionColor(new Color(0xFEAA4E));
        textArea.setBackground(new Color(0xFFE9BC));

        textArea.addCaretListener(e -> updateStats());

        JScrollPane scrollPane = new JScrollPane(textArea);

        add(scrollPane);


        // Stats panel
        JPanel statsPanel = new JPanel();
        wordsCount = new JLabel("Words: 0");
        JLabel separator = new JLabel(" | ");
        charsCount = new JLabel("Characters: 0");

        statsPanel.add(wordsCount);
        statsPanel.add(separator);
        statsPanel.add(charsCount);
        add(statsPanel, BorderLayout.SOUTH);

        // Top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JLabel labelFind = new JLabel("Find:");
        JTextField field = new JTextField(10);
        JButton buttonFind = new JButton("Find");
        buttonFind.setBackground(new Color(0xE37000));
        buttonFind.addActionListener(e -> {
            String targetString = field.getText();
            if(!targetString.isEmpty()){
                String fullText = textArea.getText();
                int startPosition = textArea.getSelectionEnd();

                int index = fullText.indexOf(targetString, startPosition);
                if(index < 0){
                    index = fullText.indexOf(targetString);
                }


                if(index >= 0){
                    textArea.requestFocusInWindow();
                    textArea.select(index, index + targetString.length());
                }else{
                    JOptionPane.showMessageDialog(textArea,
                            "String not found: "+ targetString);
                }

            }
        });

        topPanel.add(labelFind);
        topPanel.add(field);
        topPanel.add(buttonFind);

        add(topPanel, "North");


        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        // Menus
        JMenu file = new JMenu("File");
        JMenu view = new JMenu("View");
        // Menu items
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");

        newFile.addActionListener(e-> {
            if(JOptionPane.showConfirmDialog(textArea,"Are you sure?","Exit and Create New Notepad", JOptionPane.YES_NO_OPTION) == 0) {
                dispose();
                new Notepad();
            }
        });

        exit.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(textArea,"Are you sure?","Exit", JOptionPane.YES_NO_OPTION) == 0) {
                System.exit(0);
            }

        });

        save.addActionListener(new SaveFileOption(textArea));
        open.addActionListener(e -> openFile());

        file.add(newFile);
        file.add(save);
        file.add(open);
        file.add(exit);

        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clear = new JMenuItem("Clear All");
        JMenuItem changeColor = new JMenuItem("Text Color");

        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clear);
        view.add(changeColor);

        clear.addActionListener(e -> textArea.setText(""));
        changeColor.addActionListener(e -> {
            Color c = JColorChooser.showDialog(textArea, "Choose text color", textArea.getForeground());
            textArea.setForeground(c);
        });
        zoomIn.addActionListener(e -> adjustTextSize(5));
        zoomOut.addActionListener(e -> adjustTextSize(-5));


        menuBar.add(file);
        menuBar.add(view);
        setJMenuBar(menuBar);

        setVisible(true);
    }

    private void adjustTextSize(int delta) {
        int size = textArea.getFont().getSize() + delta;

        size = Math.min(60, size);
        size = Math.max(20, size);
        
        textArea.setFont(new Font(textArea.getFont().getName(),
                textArea.getFont().getStyle(),
                size));
    }

    void updateStats() {
        String text = textArea.getText();
        String trimmed = text.trim();
        String [] words = text.split("\\s+");
        if(text.length() == 0) wordsCount.setText("Words: 0");
        else wordsCount.setText("Words: " + words.length);


        // chars
        String noSpaces = text.replace(" ","").replace("\n","");
        charsCount.setText("Characters: " + noSpaces.length());
    }

    void openFile(){
        // simpler version
        String filename = JOptionPane.showInputDialog(textArea, "Enter name of the file (e.g. notes.txt):");

        // if user clicked cancel or x
        if (filename == null) {
            return;
        }

        while (!filename.endsWith(".txt")) {
            JOptionPane.showMessageDialog(textArea,
                    "File name must end with .txt",
                    "Open",
                    JOptionPane.WARNING_MESSAGE);
            filename = JOptionPane.showInputDialog(textArea, "Enter name of the file (e.g. notes.txt):");

            // if user clicked cancel or x
            if (filename == null) {
                return;

            }
        }

        // do the writing to the file
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            //textArea.setText(reader.readAllAsString());
            String line;
            String text = "";
            while ((line = reader.readLine()) != null){
                text += line + "\n";
            }

            textArea.setText(text);


            JOptionPane.showMessageDialog(textArea,
                    "File " + filename + " opened successfully!",
                    "Open",
                    JOptionPane.INFORMATION_MESSAGE);
        }catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(textArea,
                    filename + " does not exist!",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not saved the file. ERROR: " + e.getMessage(),
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}

