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
    Notepad(){
        //JFrame frame = new JFrame();
        setTitle("Notepad 2.0");
        // setBounds(x,y,width,height)
        setBounds(500,200,900,700);
        //setSize(200,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // textArea
         textArea = new JTextArea();
         textArea.setFont(new Font("Monospaced",Font.PLAIN, 30));
         textArea.setLineWrap(true);
         textArea.setWrapStyleWord(true);
         // caret
         textArea.setCaretColor(new Color(0x316CE7));
         textArea.setSelectionColor(new Color(0x91A8FC));

         // add functionality to text area (to caret)

         textArea.addCaretListener((e) -> updateTextStats());

         JScrollPane scrollPane = new JScrollPane(textArea);

         add(scrollPane);


         // stats panel
        JPanel statsPanel = new JPanel();
        wordsCount = new JLabel("Words: 0");
        JLabel separator = new JLabel("   |   ");
        charsCount = new JLabel("Characters: 0");

        statsPanel.add(wordsCount);
        statsPanel.add(separator);
        statsPanel.add(charsCount);
        add(statsPanel, BorderLayout.SOUTH);

        // top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JLabel findLabel = new JLabel("Find:");
        JTextField findField = new JTextField(10);
        JButton findButton = new JButton("Find");

        findButton.addActionListener((e) -> {
            String findText = findField.getText();
            if(!findText.isEmpty()){
                String fullText = textArea.getText();
                int startingPosition = textArea.getSelectionEnd();

                int index = fullText.indexOf(findText, startingPosition);

                // check if -1 and check from the beginning
                if(index < 0){
                    index = fullText.indexOf(findText); // start from 0
                }

                if(index >= 0) {
                    // highlight it if found
                    textArea.requestFocusInWindow(); // moves focus back to textArea
                    textArea.select(index, index + findText.length());
                }else{
                    JOptionPane.showMessageDialog(topPanel,"String not found: " + findText);
                }
            }
        });

        ImageIcon icon = new ImageIcon("search.png");
        findButton.setIcon(icon);
        findButton.setBackground(Color.green);

        topPanel.add(findLabel);
        topPanel.add(findField);
        topPanel.add(findButton);


        add(topPanel,BorderLayout.NORTH);


        // Menu bar
        JMenuBar menuBar = new JMenuBar();

        // menu
        JMenu file = new JMenu("File");

        // Menu items
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");


        file.add(newFile);
        file.add(save);
        file.add(open);
        file.add(exit);

        // add functionalities
        newFile.addActionListener(e -> {
            dispose();
            new Notepad();
        });

        exit.addActionListener(e -> {
            System.exit(0);
        });

        save.addActionListener(e -> saveFile());
        open.addActionListener(e -> openFile());

        menuBar.add(file);
        // view menu
        JMenu view = new JMenu("View");

        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clearAll = new JMenuItem("Clear All");
        JMenuItem textColor = new JMenuItem("Text Color");

        clearAll.addActionListener(e -> {
            textArea.setText("");
        });

        textColor.addActionListener(e ->{
            Color color = JColorChooser.showDialog(textArea, "Choose text color", textArea.getForeground());
            textArea.setForeground(color);
        });

        zoomIn.addActionListener(e -> updateTextSize(5));
        zoomOut.addActionListener(e -> updateTextSize(-5));

        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clearAll);
        view.add(textColor);

        menuBar.add(view);

        // setMenuBar
        setJMenuBar(menuBar);
        setVisible(true);
    }

    void updateTextSize(int delta) {
        Font currentFont = textArea.getFont();
        int size = currentFont.getSize();

        size += delta;

        size = Math.min(60,size);
        size = Math.max(16,size);

        Font newFont = new Font(currentFont.getName(), currentFont.getStyle(), size);
        textArea.setFont(newFont);
    }

    void updateTextStats() {
        String text = textArea.getText();
        String trimmed = text.trim();
        String [] words = trimmed.split(", |,|\\s+");
        if(text.isEmpty()) wordsCount.setText("Words: " + 0);
        else wordsCount.setText("Words: " + words.length);

        // chars
        String noSpaces = text.replace(" ", "").replace("\n","").replace("\t","");
        //System.out.println(noSpaces);
        charsCount.setText("Characters: " + noSpaces.length());
    }

    void saveFile(){
        // filename
        // simpler way
        String fileName = JOptionPane.showInputDialog(textArea,
                "Enter file name (e.g. notes.txt):",
                "Save",
                JOptionPane.QUESTION_MESSAGE);

        if(fileName == null){
            // if user clicks cancel
            return;
        }

        // .txt
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(textArea,"File name must ent with .txt");
            fileName = JOptionPane.showInputDialog(textArea,
                    "Enter file name (e.g. notes.txt):",
                    "Save",
                    JOptionPane.QUESTION_MESSAGE);
            if(fileName == null){
                // if user clicks cancel
                return;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            writer.write(textArea.getText());
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not save the file: "+ e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    void openFile(){
        // filename
        // simpler way
        String fileName = JOptionPane.showInputDialog(textArea,
                "Enter file name (e.g. notes.txt):",
                "Open",
                JOptionPane.QUESTION_MESSAGE);

        if(fileName == null){
            // if user clicks cancel
            return;
        }

        // .txt
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(textArea,"File name must ent with .txt");
            fileName = JOptionPane.showInputDialog(textArea,
                    "Enter file name (e.g. notes.txt):",
                    "Open",JOptionPane.QUESTION_MESSAGE);
            if(fileName == null){
                // if user clicks cancel
                return;
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            // clean existing text
            textArea.setText("");

            // read line by line
            String line;
            String fullText = "";
            while ((line = reader.readLine()) != null){
                fullText += line + "\n";
            }

            textArea.setText(fullText);

            //textArea.setText(reader.readAllAsString());

        }catch (FileNotFoundException e){
                JOptionPane.showMessageDialog(textArea,
                        "File does not exist: " + fileName,
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,
                    "Could not open the file: "+ e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
