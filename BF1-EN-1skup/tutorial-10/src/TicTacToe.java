import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    // fields
    JFrame frame;
    JButton [][] buttons = new JButton[3][3]; // 2D array of buttons
    Font font = new Font("Serif", Font.BOLD,40);
    Color xColor = new Color(190, 246, 169);
    Color oColor = new Color(0x98C6FE);
    String currentSign = "X";
    JLabel status;
    JButton newGame;

    // constructor
    TicTacToe(){
        frame = new JFrame("TicTacToe");
        frame.setSize(800,900);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        // create grid panel
        JPanel grid = new JPanel(new GridLayout(3,3));
        // GridLayout(rows,cols)
        //grid.setLayout(new GridLayout(3,3));
        //grid.setBackground(Color.yellow);

        // add buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].setFont(font);
                buttons[i][j].setFocusable(false);
                grid.add(buttons[i][j]);
            }
        }

        // status label
        status = new JLabel("X turn");
        status.setForeground(xColor);
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        status.setBackground(new Color(0x9192FC));
        // by default many swing components are transparent
        status.setOpaque(true);
        frame.add(status, BorderLayout.NORTH);
        // new game button
        newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(0x9192FC));
        newGame.setFocusable(false);
        newGame.addActionListener(new ButtonPressed(this, -1, -1));
//        newGame.addActionListener((e) -> {
//            frame.dispose();
//            new TicTacToe();
//        });
        frame.add(newGame, BorderLayout.SOUTH);


        frame.add(grid);


        frame.setVisible(true);


    }

    static void main(String[] args) {
        new TicTacToe();
    }

    public void checkForWinner() {
        // check if 3 in row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i][0],buttons[i][1],buttons[i][2])){
                win(buttons[i][0],buttons[i][1],buttons[i][2]);
                return;
            }
        }
        // check if 3 in col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[0][i],buttons[1][i],buttons[2][i])){
                win(buttons[0][i],buttons[1][i],buttons[2][i]);
                return;
            }
        }
        // check if 3 on diagonal
        if(threeEqual(buttons[0][0],buttons[1][1],buttons[2][2])){
            win(buttons[0][0],buttons[1][1],buttons[2][2]);
            return;
        }
        if(threeEqual(buttons[0][2],buttons[1][1],buttons[2][0])){
            win(buttons[0][2],buttons[1][1],buttons[2][0]);
            return;
        }

        // check for draw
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
            status.setForeground(Color.white);
        }

    }

    void win(JButton a, JButton b, JButton c) {

        // update status
        status.setText("Congrats, " + a.getText() + " won!");

        // check who won
        // color winning buttons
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
