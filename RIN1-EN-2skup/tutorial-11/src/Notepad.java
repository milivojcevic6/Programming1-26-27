import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class Notepad extends JFrame{
    public JTextArea textArea;
    public JLabel wordCount, charCount;

    // constructor
    Notepad(){
        //JFrame frame = new JFrame();
        setTitle("Notepad 2.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // setBounds allows us to also set x and y offset
        setBounds(600,200,800,600);

        // Text area in the center
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 28));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setCaretColor(new Color(0x0E0ECB));
        textArea.setSelectionColor(new Color(0x8282C3));

        textArea.addCaretListener(e -> updateTextStats());

//        textArea.addCaretListener(e -> {
//            int dot = e.getDot();
//            int mark = e.getMark();
//            if(dot == mark) System.out.println("Position of caret: " + dot);
//            else System.out.println("Marked from " +dot + " to " + mark);
//        });

        // to allow scrolling
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane);



        // top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel searchLabel = new JLabel("Find:");
        JTextField searchField = new JTextField(10);
        JButton searchButton = new JButton("Find");

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String text = textArea.getText();
                String searchText = searchField.getText();

                if(!searchText.isEmpty()){
                    // we need to find first index of substring
                    int startIndex = textArea.getSelectionEnd();

                    int index = text.indexOf(searchText, startIndex);

                    if(index < 0) index = text.indexOf(searchText, 0);

                    if(index >= 0){
                        textArea.requestFocusInWindow(); // to move focus back to textArea
                        textArea.select(index, index+searchText.length());
                    }else{
                        JOptionPane.showMessageDialog(textArea, "String not found: "+searchText);
                    }
                }
            }
        });

        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchButton);

        add(topPanel, BorderLayout.NORTH);

        // bottom panel for stats
        JPanel statsPanel = new JPanel();
        wordCount = new JLabel("Words: 0");
        JLabel separator = new JLabel(" | ");
        charCount = new JLabel("Characters: 0");

        statsPanel.add(wordCount);
        statsPanel.add(separator);
        statsPanel.add(charCount);

        add(statsPanel, BorderLayout.SOUTH);


        // Menu bar
        JMenuBar menuBar = new JMenuBar();

        // FILE MENU
        JMenu file = new JMenu("File");

        JMenuItem newNotepad = new JMenuItem("New");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem exit = new JMenuItem("Exit");

        exit.addActionListener(e -> System.exit(0));
        newNotepad.addActionListener(e -> {
            dispose();
            new Notepad();
        });

        save.addActionListener(new SaveFileAction(this));
        open.addActionListener(new OpenFileAction(this));

        file.add(newNotepad);
        file.add(save);
        file.add(open);
        file.add(exit);

        JMenu view = new JMenu("View");
        JMenuItem zoomIn = new JMenuItem("Zoom In");
        JMenuItem zoomOut = new JMenuItem("Zoom Out");
        JMenuItem clearAll = new JMenuItem("Clear All");
        JMenuItem changeColor = new JMenuItem("Text Color");

        zoomIn.addActionListener(e -> adjustTextSize(5));
        zoomOut.addActionListener(e -> adjustTextSize(-5));
        clearAll.addActionListener(e -> textArea.setText(""));
        changeColor.addActionListener(e-> {
            Color color = JColorChooser.showDialog(this,"Choose text color",textArea.getForeground());
            textArea.setForeground(color);
        });

        view.setMnemonic(KeyEvent.VK_V);
        zoomIn.setMnemonic(KeyEvent.VK_Z);


        view.add(zoomIn);
        view.add(zoomOut);
        view.add(clearAll);
        view.add(changeColor);

        menuBar.add(file);
        menuBar.add(view);
        // setMenuBar
        setJMenuBar(menuBar);


        // last on Mac
        setVisible(true);
    }

    void updateTextStats() {
        String text = textArea.getText();
        String trimmed = text.trim();
        //System.out.println(text);
        if(text.isEmpty())  wordCount.setText("Words: 0");
        else {
            int totalWords = text.split("\\s+").length;
            wordCount.setText("Words: " + totalWords);
        }

        // remove empty spaces
        String noSpaces = text.replace(" ", "").replace("\n","").replace("\t","");
//        System.out.println(noSpaces);
        int totalChars = noSpaces.length();
        charCount.setText("Characters: " + totalChars);
    }

    void adjustTextSize(int delta){
        Font font = textArea.getFont();
        int size = font.getSize() + delta;

        size = Math.min(60,size);
        size = Math.max(16, size);

        textArea.setFont(new Font(font.getName(), font.getStyle(), size));
    }
}
