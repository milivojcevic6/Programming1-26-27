import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class Notepad extends JFrame{
    // Fields
    JTextArea textArea;
    JLabel wordsCount, charsCount;
    // Constructor
    public Notepad(){
        //JFrame frame = new JFrame();
        //setSize(400,400);
        setBounds(600,200, 700,500);
        setTitle("Notepad DIY");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Text area in the center
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced",Font.PLAIN,30));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(0xFFF2D1));
        textArea.setCaretColor(new Color(0xFD7B00));
        textArea.setSelectionColor(new Color(0xF6B55A));

        // caret listener
        textArea.addCaretListener((e) -> updateTextStats());

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);

        // stats panel
        JPanel statsPanel = new JPanel();
        wordsCount = new JLabel("Words: 0");
        JLabel separator = new JLabel(" | ");
        charsCount = new JLabel("Characters: 0");

        statsPanel.add(wordsCount);
        statsPanel.add(separator);
        statsPanel.add(charsCount);

        // top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JLabel labelFind = new JLabel("Find:");
        JTextField fieldFind = new JTextField(10);
        JButton buttonFind = new JButton("Find");
        buttonFind.setBackground(new Color(0xFE8B1A));

        buttonFind.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String targetText = fieldFind.getText();
                if(!targetText.isEmpty()){
                   String fullText = textArea.getText();

                   int startPosition = textArea.getSelectionEnd();

                   int index = fullText.indexOf(targetText, startPosition);

                   if(index < 0){
                       index = fullText.indexOf(targetText);
                   }

                   if(index >= 0){
                       // it was found
                       textArea.requestFocusInWindow();
                       textArea.select(index, index + targetText.length());
                   }else{
                       JOptionPane.showMessageDialog(textArea,
                               "Text not found: "+ targetText);
                   }
                }
            }
        });

        topPanel.add(labelFind);
        topPanel.add(fieldFind);
        topPanel.add(buttonFind);


        // Menus
        JMenuBar menuBar = new JMenuBar();

        // Menu
        JMenu file = new JMenu("File");
        JMenu view = new JMenu("View");

        // menu items
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");

        newFile.addActionListener(e -> {
            dispose();
            new Notepad();
        });

        exit.addActionListener(e -> System.exit(0));
        save.addActionListener(new SaveFileOption(textArea));
        open.addActionListener(e -> openFile());

        file.add(newFile);
        file.add(save);
        file.add(open);
        file.add(exit);

        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clear = new JMenuItem("Clear All");
        JMenuItem colorChange = new JMenuItem("Text Color");

        clear.addActionListener(e -> textArea.setText(""));
        colorChange.addActionListener(e -> {
            Color color = JColorChooser.showDialog(textArea,"Choose text color",textArea.getForeground());
            if(color == null) return;
            textArea.setForeground(color);
        });

        zoomIn.addActionListener(e -> adjustSize(5));
        zoomOut.addActionListener(e -> adjustSize(-5));

        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clear);
        view.add(colorChange);

        menuBar.add(file);
        menuBar.add(view);
        setJMenuBar(menuBar);

        add(topPanel,"North");
        add(statsPanel, BorderLayout.SOUTH);
        setVisible(true);

    }

    void adjustSize(int delta) {
        Font current = textArea.getFont();
        int size = current.getSize() + delta;

        size = Math.min(60,size);
        size = Math.max(20,size);
        textArea.setFont(new Font(current.getName(),current.getStyle(),size));
    }

    void updateTextStats() {
        // get number of words
        String text = textArea.getText();
        String trimmer = text.trim();

        String [] words = trimmer.split("\\s+");
        // "I am programmer" -> {"I","am","programmer"} -> length of array
        if(text.length() == 0) wordsCount.setText("Words: 0");
        else wordsCount.setText("Words: " + words.length);

        // count characters but ignore spaces and new line chars
        String noSpaces = text.replace(" ","").replace("\n","");
        charsCount.setText("Characters: " + noSpaces.length());
    }

    void openFile(){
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
                    "Open",
                    JOptionPane.WARNING_MESSAGE
            );

            filename = JOptionPane.showInputDialog(textArea,
                    "Enter file name (e.g. notes.txt):");

            // if user presses x or cancel do nothing
            if(filename == null){
                return;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            //textArea.setText(reader.readAllAsString());

            String line;
            String text = "";
            while ((line = reader.readLine()) != null){
                text += line + "\n";
            }

            textArea.setText(text);

            JOptionPane.showMessageDialog(textArea,
                    "File opened: " + filename,
                    "Open",
                    JOptionPane.INFORMATION_MESSAGE);
        }catch (FileNotFoundException e){
            JOptionPane.showMessageDialog(textArea,
                    "File " + filename + " does not exist!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not open the file. Exception: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}