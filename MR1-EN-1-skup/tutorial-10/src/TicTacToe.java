import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    // fields
    JFrame frame;
    JButton [][] buttons = new JButton[3][3]; // 2D array with buttons 3x3
    Font font = new Font("Serif", Font.BOLD, 40);
    Color xColor = new Color(255, 0,0);
    Color oColor = new Color(0, 38, 255);
    String currentSign = "X";
    JLabel status;
    JButton newGame;
        // contructor
    TicTacToe(){
        frame = new JFrame("TicTacToe");
        // set size
        frame.setSize(800,900);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // grid with buttons
        JPanel grid = new JPanel(new GridLayout(3,3));
        //grid.setLayout(new GridLayout(3,3));
        //grid.setBackground(Color.yellow);
        frame.add(grid);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                buttons[i][j].setFocusable(false);
                grid.add(buttons[i][j]);
            }
        }

        // Status label/bar
        status = new JLabel("X turn");
        status.setFont(font);
        status.setBackground(new Color(187, 165, 232));
        status.setForeground(xColor);
        // some of swing components are transparent
        status.setOpaque(true);
        status.setHorizontalAlignment(JLabel.CENTER);
        frame.add(status, BorderLayout.NORTH);

        // new game button
        newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(187, 165, 232));
        newGame.addActionListener(new ButtonPressed(this, -1,-1));
//        newGame.addActionListener((e) -> {
//            frame.dispose();
//            new TicTacToe();
//        });
        frame.add(newGame, "South");

        // set visible
        frame.setVisible(true);
    }

    // methods

    static void main(String[] args) {
       new TicTacToe();
    }

    public void checkForWinner() {
        // 3 in row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i][0],buttons[i][1],buttons[i][2])){
                win(buttons[i][0],buttons[i][1],buttons[i][2]);
                return;
            }
        }
        // 3 in col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[0][i],buttons[1][i],buttons[2][i])){
                win(buttons[0][i],buttons[1][i],buttons[2][i]);
                return;
            }
        }
        // 3 on diagonal
        if(threeEqual(buttons[0][0],buttons[1][1],buttons[2][2])){
            win(buttons[0][0],buttons[1][1],buttons[2][2]);
            return;
        }

        if(threeEqual(buttons[0][2],buttons[1][1],buttons[2][0])){
            win(buttons[0][2],buttons[1][1],buttons[2][0]);
            return;
        }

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

    private void win(JButton a, JButton b, JButton c) {
        status.setText("Congrats, " + a.getText()+ " won!");

        if(a.getText().equals("X")){
            status.setForeground(xColor);
            a.setBackground(xColor);
            c.setBackground(xColor);
            b.setBackground(xColor);
        }else {
            status.setForeground(oColor);
            a.setBackground(oColor);
            c.setBackground(oColor);
            b.setBackground(oColor);
        }


        // disable all buttons after win
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
               buttons[i][j].setEnabled(false);
            }
        }
    }

    private boolean threeEqual(JButton a, JButton b, JButton c) {
        String aText = a.getText();
        String bText = b.getText();
        String cText = c.getText();

        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }
}
