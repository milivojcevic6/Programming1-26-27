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
        // setSize()
        setBounds(500,200,800,700);
        setTitle("Notepad DIY");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // textArea
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced",Font.PLAIN, 30));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        // caret - blinking cursor
        textArea.setCaretColor(new Color(0x1289CD));
        textArea.setSelectionColor(new Color(0xB914BE));
        textArea.setBackground(new Color(0xF9F9BA));

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);
        // stats panel
        JPanel statsPanel = new JPanel();
        wordsCount = new JLabel("Words: 0");
        JLabel separator = new JLabel("   |   ");
        charsCount = new JLabel("Characters: 0");

        textArea.addCaretListener((e) -> updateStats());

        statsPanel.add(wordsCount);
        statsPanel.add(separator);
        statsPanel.add(charsCount);
        add(statsPanel, BorderLayout.SOUTH);

        // top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel findLabel = new JLabel("Find:");
        JTextField findField = new JTextField(10);
        JButton findButton = new JButton("Find");
        findButton.setBackground(new Color(0x63BF56));

        findButton.addActionListener(e -> {
            String targetText = findField.getText();
            // check if empty
            if(!targetText.isEmpty()){
                String fullText = textArea.getText();
                int startingPosition = textArea.getSelectionEnd();

                int index = fullText.indexOf(targetText,startingPosition);
                if(index < 0){
                    index = fullText.indexOf(targetText);
                }


                if(index >= 0){
                    textArea.requestFocusInWindow();
                    // means it found at least one occurrence
                    textArea.select(index, index + targetText.length());
                }else {
                    JOptionPane.showMessageDialog(textArea,"String not found: " + targetText);
                }

            }
        });

        topPanel.add(findLabel);
        topPanel.add(findField);
        topPanel.add(findButton);
        add(topPanel, BorderLayout.NORTH);

        // MENU
        // JMenuBar
        JMenuBar menuBar = new JMenuBar();

        // JMenu
        JMenu file = new JMenu("File");
        JMenu view = new JMenu("View");

        // menu items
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


        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clearAll = new JMenuItem("Clear All");
        JMenuItem changeColor = new JMenuItem("Text Color");

        clearAll.addActionListener(e -> textArea.setText(""));
        changeColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(textArea,"Select text color",textArea.getForeground());
            if(color == null) return;
            // if user clicks cancel
            textArea.setForeground(color);
        });
        zoomIn.addActionListener(e-> adjustTextSize(5));
        zoomOut.addActionListener(e-> adjustTextSize(-5));

        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clearAll);
        view.add(changeColor);


        menuBar.add(file);
        menuBar.add(view);
        setJMenuBar(menuBar);
        // this needs to be last line on Mac OS
        setVisible(true);
    }

    private void adjustTextSize(int delta) {
        Font currentFont = textArea.getFont();
        int size = currentFont.getSize();
        size += delta;

        size = Math.max(size, 16);
        size = Math.min(size, 60);

        Font newFont = new Font(currentFont.getName(), currentFont.getStyle(),size);
        textArea.setFont(newFont);
    }

    void updateStats() {
        String text = textArea.getText();
        String trimmed = text.trim();

        String [] words = trimmed.split("\\s+");
        if(text.isEmpty()) wordsCount.setText("Words: 0");
        else wordsCount.setText("Words: "+words.length);

        String textWithNoSpaces = text.replace(" ","").replace("\n","").replace("\t","");
        //System.out.println(textWithNoSpaces);
        charsCount.setText("Characters: " + textWithNoSpaces.length());
    }

    void saveFile(){
        // simpler version
        String fileName = JOptionPane.showInputDialog(textArea,
                "Enter name of the file (e.g. notes.txt):");

        // check if user pressed cancel
        if(fileName == null){
            return;
        }

        // make sure that file ends with txt
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(textArea,
                    "File name must end with .txt",
                    "Save",
                    JOptionPane.WARNING_MESSAGE);

            fileName = JOptionPane.showInputDialog(textArea,
                    "Enter name of the file (e.g. notes.txt):");

            // check if user pressed cancel
            if(fileName == null){
                return;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(textArea,"File saved.",
                    "Save",JOptionPane.INFORMATION_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,"Could not save the file. " + e.getMessage(),
                    "Error",JOptionPane.ERROR_MESSAGE);
        }
    }

    void openFile(){
        // simpler version
        String fileName = JOptionPane.showInputDialog(textArea,
                "Enter name of the file (e.g. notes.txt):");

        // check if user pressed cancel
        if(fileName == null){
            return;
        }

        // make sure that file ends with txt
        while (!fileName.endsWith(".txt")){
            JOptionPane.showMessageDialog(textArea,
                    "File name must end with .txt",
                    "Open",
                    JOptionPane.WARNING_MESSAGE);

            fileName = JOptionPane.showInputDialog(textArea,
                    "Enter name of the file (e.g. notes.txt):");

            // check if user pressed cancel
            if(fileName == null){
                return;
            }



        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            // clear current text
            textArea.setText("");

            //String text = reader.readAllAsString();
            String line;
            String text = "";
            while ((line = reader.readLine()) != null){
                text += line + "\n";
            }

            textArea.setText(text);

            JOptionPane.showMessageDialog(textArea,"File opened.",
                    "Open",JOptionPane.INFORMATION_MESSAGE);
        }catch (IOException e){
            JOptionPane.showMessageDialog(textArea,"Could not save the file. " + e.getMessage(),
                    "Error",JOptionPane.ERROR_MESSAGE);
        }
    }


}
