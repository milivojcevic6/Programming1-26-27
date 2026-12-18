import javax.swing.*;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class Notepad extends JFrame{
    // fields
    JTextArea textArea;
    JLabel wordCount, charCount;

    Notepad(){
        // frame
        //JFrame frame = new JFrame();
        setTitle("Notepad");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // setBounds(x,y,width, height) - now we also provide position
        setBounds(600,200, 900,700);

        // add text area
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 28));
        textArea.setCaretColor(new Color(0x1D7203));
        textArea.setSelectionColor(new Color(0xE1E11B));

        textArea.addCaretListener(e -> updateTextStats());
//        textArea.addCaretListener(e -> {
//            int dot = e.getDot();
//            int mark = e.getMark();
//
//            if(dot == mark){
//                System.out.println("Caret at position: " + dot);
//            }else{
//                System.out.println("Selected from " + dot + " to " + mark);
//            }
//        });

        JScrollPane scrollPane = new JScrollPane(textArea);

        add(scrollPane, BorderLayout.CENTER);

        // Top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel findLabel = new JLabel("Find: ");
        JTextField findField = new JTextField(10);
        JButton findButton = new JButton("Find");

        // add logic to the button
        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String searchText = findField.getText();
                //System.out.println(searchText);
                if(searchText.isEmpty()){
                   return;
                }else{
                    String text = textArea.getText();
                    int startPosition = textArea.getSelectionEnd();

                    int index = text.indexOf(searchText, startPosition);
                    // if index is -1 it means not found
                    if(index < 0) {
                        index = text.indexOf(searchText, 0);
                    }
                    if(index >= 0){
                        textArea.requestFocusInWindow();
                        textArea.select(index, index + searchText.length());
                    }else {
                        JOptionPane.showMessageDialog(textArea, "Text not found: " + searchText);
                    }

                }
            }
        });


        topPanel.add(findLabel);
        topPanel.add(findField);
        topPanel.add(findButton);
        add(topPanel, BorderLayout.NORTH);
        // this needs to be last thing on MacOS
        setVisible(true);

        // bottom panel - stats
        JPanel statsPanel = new JPanel();

        wordCount = new JLabel("Words: 0");
        JLabel separator = new JLabel("                        |                        ");
        charCount = new JLabel("Charachers: 0");

        statsPanel.add(wordCount);
        statsPanel.add(separator);
        statsPanel.add(charCount);
        add(statsPanel, BorderLayout.SOUTH);

        // create menus
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu file = new JMenu("File");

        // addd items
        JMenuItem newMenuItem = new JMenuItem("New");
        JMenuItem openMenuItem = new JMenuItem("Open");
        JMenuItem saveMenuItem = new JMenuItem("Save");
        JMenuItem exitMenuItem = new JMenuItem("Exit");

        newMenuItem.addActionListener(e ->{
            dispose();
            new Notepad();
        });

        exitMenuItem.addActionListener(e -> System.exit(0));
        saveMenuItem.addActionListener(new SaveFileAction(this));
        openMenuItem.addActionListener(new OpenFileAction(this));


        file.add(newMenuItem);
        file.add(openMenuItem);
        file.add(saveMenuItem);
        file.add(exitMenuItem);

        // View menu
        JMenu view = new JMenu("View");

        JMenuItem zoomInMenuItem = new JMenuItem("Zoom In");
        JMenuItem zoomOutMenuItem = new JMenuItem("Zoom Out");
        JMenuItem clearAllMenuItem = new JMenuItem("Clear All");
        JMenuItem textColorMenuItem = new JMenuItem("Text Color");

        zoomInMenuItem.addActionListener(e -> adjustTextSize(5));
        zoomOutMenuItem.addActionListener(e -> adjustTextSize(-5));

        clearAllMenuItem.addActionListener(e -> textArea.setText(""));

        textColorMenuItem.addActionListener(e -> {
            Color color = JColorChooser.showDialog(this, "Choose a color for text", textArea.getForeground());
            if(color != null) textArea.setForeground(color);
        });

        // to make it work when you press alt + V
        view.setMnemonic(KeyEvent.VK_V);
        zoomInMenuItem.setMnemonic(KeyEvent.VK_I);

        view.add(zoomInMenuItem);
        view.add(zoomOutMenuItem);
        view.add(clearAllMenuItem);
        view.add(textColorMenuItem);

        menuBar.add(file);
        menuBar.add(view);


        setJMenuBar(menuBar);

    }

    void adjustTextSize(int delta) {
        Font font = textArea.getFont();
        int size = font.getSize() + delta;

        // max and min size
        size = Math.max(16, size);
        size = Math.min(60,size);
        textArea.setFont(new Font(font.getName(), font.getStyle(), size));
    }

    void updateTextStats() {
        String text = textArea.getText();
        String trimmed = text.trim();
        String [] words = trimmed.split("\\s+");
        wordCount.setText("Words: " + words.length);

        String noSpaces = text.replace(" ", "").replace("\n","").replace("\t","");
        //System.out.println(noSpaces);
        charCount.setText("Characters: " + noSpaces.length());
    }
}
