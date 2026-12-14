import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    // fields
    JFrame frame;
    JLabel status;
    JButton [][] buttons = new JButton[3][3];
    Font font = new Font("Serif", Font.BOLD, 40);
    Color xColor = new Color(0x2D6CEB);
    Color oColor = new Color(0xFF5252);
    String currentSign = "X";
    JButton newGame;
    TicTacToe(){
        frame = new JFrame("TicTacToe");
        // set size
        frame.setSize(800,900);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //create grid panel and add it to center
        JPanel grid = new JPanel(new GridLayout(3,3));
        //grid.setLayout(new GridLayout(3,3));
//        grid.setBackground(Color.yellow);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                buttons[i][j].setFocusable(false);
                grid.add(buttons[i][j]);
            }
        }

        // Status label
        status = new JLabel("X turn");
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        status.setBackground(new Color(0xFC85DE));
        status.setForeground(xColor);
        // by default many swing components are transparent (JLabel for example)
        status.setOpaque(true);
        frame.add(status, BorderLayout.NORTH);

        // new game button
        newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(0xFC85DE));
//        newGame.addActionListener(new ButtonPressed(this, -1, -1));
        newGame.addActionListener((e) -> {
            frame.dispose();
            new TicTacToe();
        }); // anonymous function
        frame.add(newGame, BorderLayout.SOUTH);

        frame.add(grid);
        // set visible
        frame.setVisible(true);
    }

    static void main(String[] args) {
        new TicTacToe();
    }

    void chekForWinner() {
        // 3 in a row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i][0],buttons[i][1],buttons[i][2])){
                win(buttons[i][0],buttons[i][1],buttons[i][2]);
                return;
            }
        }
        // 3 in a col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[0][i],buttons[1][i],buttons[2][i])){
                win(buttons[0][i],buttons[1][i],buttons[2][i]);
                return;
            }
        }
        // 3 on a diagonal
        if(threeEqual(buttons[0][0],buttons[1][1],buttons[2][2])){
            win(buttons[0][0],buttons[1][1],buttons[2][2]);
            return;
        }

        if(threeEqual(buttons[0][2],buttons[1][1],buttons[2][0])){
            win(buttons[0][2],buttons[1][1],buttons[2][0]);
            return;
        }

        // check for draw
        // all buttons are disables and no winner
        boolean isDraw = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].isEnabled()) {
                    isDraw = false;
                    break;
                }
            }
        }

        if(isDraw){
            status.setText("DRAW");
            status.setForeground(Color.black);
        }

    }

    void win(JButton a, JButton b, JButton c) {


        // change status
        status.setText("Conratulations, "+ a.getText() + " won!");
        status.setForeground(a.getText().equals("X") ? xColor : oColor);
        if(a.getText().equals("X")){
            a.setBackground(xColor);
            b.setBackground(xColor);
            c.setBackground(xColor);
        }else{
            a.setBackground(oColor);
            b.setBackground(oColor);
            c.setBackground(oColor);
        }

        // disable all buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }

    }

    boolean threeEqual(JButton a, JButton b, JButton c) {
        String aText = a.getText();
        String bText = b.getText();
        String cText = c.getText();

        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }
}
