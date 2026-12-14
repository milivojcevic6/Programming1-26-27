import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToe {
    // fields
    JFrame frame;
    JButton [][] buttons = new JButton[3][3];
    JLabel status;
    JButton newGame;
    Font font = new Font("Serif", Font.BOLD, 40);
    Color xColor = new Color(0xFF8484);
    Color oColor = new Color(0x76ED7F);
    String currentSign = "X";
    // constructor
    TicTacToe(){
       // Frame
        frame = new JFrame();
        frame.setTitle("TicTacToe");
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);

        // WE need a panel
        JPanel gameGrid = new JPanel(new GridLayout(3,3));
        //gameGrid.setLayout(new GridLayout(3,3));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i,j));
                buttons[i][j].setFocusable(false);
                gameGrid.add(buttons[i][j]);
            }
        }

        // Status label at top
        status = new JLabel("X turn");
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        status.setBackground(new Color(0x771F1F));
        status.setForeground(xColor);
        // many components in Swing are transparent
        status.setOpaque(true);
        frame.add(status, BorderLayout.NORTH);

        // new game button
        newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(0x771F1F));
        newGame.setForeground(new Color(0xFFF4F4));
        newGame.setFocusable(false);
        //newGame.addActionListener(new ButtonPressed(this, -1,-1));
        newGame.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                frame.dispose();
                new TicTacToe();
            }
        });
        frame.add(newGame, BorderLayout.SOUTH);

        frame.add(gameGrid);
    }

    static void main(String[] args) {
        new TicTacToe();
    }

    void checkForWinner() {
        // check for 3 in row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i])){
                win(buttons[i]);
                return;
            }
        }
        // check for 3 in col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(new JButton[]{buttons[0][i],buttons[1][i],buttons[2][i]})){
                win(new JButton[]{buttons[0][i],buttons[1][i],buttons[2][i]});
                return;
            }
        }
        // check for 3 on diagonal

        if(threeEqual(new JButton[]{buttons[0][0],buttons[1][1],buttons[2][2]})){
            win(new JButton[]{buttons[0][0],buttons[1][1],buttons[2][2]});
            return;
        }

        if(threeEqual(new JButton[]{buttons[0][2],buttons[1][1],buttons[2][0]})){
            win(new JButton[]{buttons[0][2],buttons[1][1],buttons[2][0]});
            return;
        }

        // check for draw
        boolean isDraw = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].isEnabled()) isDraw = false;
            }
        }

        if(isDraw){
            status.setText("DRAW");
            status.setForeground(Color.white);
        }


    }

    private void win(JButton[] btns) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }

        status.setText("Conratulations, "+ btns[0].getText() + " won!");
        if(btns[0].getText().equals("X")){
            status.setForeground(xColor);
            for (int i = 0; i < 3; i++) {
                btns[i].setBackground(xColor);
            }
        }else {
            status.setForeground(oColor);
            for (int i = 0; i < 3; i++) {
                btns[i].setBackground(oColor);
            }
        }
    }

    boolean threeEqual(JButton[] row) {
        String aText = row[0].getText();
        String bText = row[1].getText();
        String cText = row[2].getText();
        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }
}
