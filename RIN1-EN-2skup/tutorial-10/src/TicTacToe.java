import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    JFrame frame;
    JButton [][] buttons = new JButton[3][3]; // 2D array with buttons
    JLabel status;
    Font font = new Font("Serif",Font.BOLD, 40);
    Color xColor = new Color(0xF55B5B);
    Color oColor = new Color(0x1C1C96);
    String currentSign = "X";
    public TicTacToe(){
        frame = new JFrame("TicTacToe");
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // create a panel and put grid inside
        JPanel center = new JPanel(new GridLayout(3,3));
        //center.setLayout(new GridLayout(3,3));

        // add clickable buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // we need to know row and column
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                center.add(buttons[i][j]);
            }
        }

        // we want some status bar at the top
        status = new JLabel("X turn");
        status.setForeground(xColor);
        status.setBackground(new Color(0xDBF9DE));
        // by default many Swing components are tranparent
        status.setOpaque(true);
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        frame.add(status, BorderLayout.NORTH);

        // add new game button
        JButton newGameButton = new JButton("New Game");
        newGameButton.setFont(font);
        newGameButton.setBackground(new Color(0xDBF9DE));
        newGameButton.addActionListener((e) -> {
            frame.dispose();
            new TicTacToe();
            return;
        });

        frame.add(newGameButton, BorderLayout.SOUTH);
        frame.add(center);
        // set visible
        frame.setVisible(true);
    }

    // check for winner
    void checkForWinner(){
        // check if 3 same signs in a row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i][0],buttons[i][1],buttons[i][2])){
                win(buttons[i][0],buttons[i][1],buttons[i][2]);
                return;
            }
        }
        // check if 3 same signs in a col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[0][i],buttons[1][i],buttons[2][i])){
                win(buttons[0][i],buttons[1][i],buttons[2][i]);
                return;
            }
        }
        // check if 3 same signs on diagonal
        if(threeEqual(buttons[0][0],buttons[1][1],buttons[2][2])){
            win(buttons[0][0],buttons[1][1],buttons[2][2]);
            return;
        }

        if(threeEqual(buttons[0][2],buttons[1][1],buttons[2][0])){
            win(buttons[0][2],buttons[1][1],buttons[2][0]);
            return;
        }

        // check for draw
        // no more empty spaces
        boolean isDraw = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].getText().isEmpty()) {
                    isDraw = false;
                    break;
                }
            }
        }

        if(isDraw){
            status.setText("Draw!");
            status.setForeground(Color.black);
        }

    }

    void win(JButton a, JButton b, JButton c) {
        // disable all button
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }

        // update status
        status.setText("Congrats, " + a.getText() + " won!");

        // change color of status
        if(a.getText().equals("X")){
            status.setForeground(xColor);
            a.setBackground(xColor);
            b.setBackground(xColor);
            c.setBackground(xColor);
        }else{
            status.setForeground(oColor);
            a.setBackground(oColor);
            b.setBackground(oColor);
            c.setBackground(oColor);
        }
    }

    boolean threeEqual(JButton a, JButton b, JButton c) {
        String aText = a.getText();
        String bText = b.getText();
        String cText = c.getText();

        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }



    static void main(String[] args) {
        new TicTacToe();
    }
}
