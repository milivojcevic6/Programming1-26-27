import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    JFrame frame;
    JButton [][] buttons = new JButton[3][3];
    JLabel status;
    String currentSign = "X";
    Font font;
    Color xColor = new Color(0x47C07A);
    Color oColor = new Color(0xC58CF0);
    // 2D array with 9 buttons (3x3)
    public TicTacToe(){
        frame = new JFrame("TicTacToe");
        // set size
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel for game grid and put it in the center
        JPanel center = new JPanel(new GridLayout(3,3));
        //center.setLayout(new GridLayout(3,3));
        center.setBackground(Color.LIGHT_GRAY);

        // Add 9 buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                center.add(buttons[i][j]);
            }
        }

        status = new JLabel("X turn");
        font = new Font("Serif", Font.BOLD, 40);
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        // Change text color
        status.setForeground(xColor);
        status.setBackground(new Color(0xEDECD2));
        // by default many Swing components are transparent
        status.setOpaque(true);
        frame.add(status, BorderLayout.NORTH);

        // new game button
        JButton newGameButton = new JButton("New game");
        newGameButton.setFont(font);
        newGameButton.setBackground(new Color(0xEDECD2));

        // add functionality to newGameButton
        newGameButton.addActionListener(e -> {
            frame.dispose();
            new TicTacToe();
            return;
        });
        frame.add(newGameButton, BorderLayout.SOUTH);

        frame.add(center);

        // set visible
        frame.setVisible(true);
    }

    void checkForWinner(){
        // check if any row has 3 same signs
        for (int i = 0; i < 3; i++){
            if(threeEqual(buttons[i][0], buttons[i][1], buttons[i][2])){
                win(buttons[i][0], buttons[i][1], buttons[i][2]);
                return;
            }
        }
        // check if any col has 3 same signs
        for (int i = 0; i < 3; i++){
            if(threeEqual(buttons[0][i], buttons[1][i], buttons[2][i])){
                win(buttons[0][i], buttons[1][i], buttons[2][i]);
                return;
            }
        }
        // check if any diagonal has 3 same signs
        if(threeEqual(buttons[0][0], buttons[1][1], buttons[2][2])){
            win(buttons[0][0], buttons[1][1], buttons[2][2]);
            return;
        }

        if(threeEqual(buttons[2][0], buttons[1][1], buttons[0][2])){
            win(buttons[2][0], buttons[1][1], buttons[0][2]);
            return;
        }

        // if draw
        boolean isDraw = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].isEnabled()) {
                    isDraw = false;
                    break; // {} were missing so it changed it to true but did not break
                }
            }
        }

        if(isDraw) {
            status.setText("DRAW!");
            status.setForeground(Color.BLACK);
        }



    }

    boolean threeEqual(JButton a, JButton b, JButton c){
        String aText = a.getText();
        String bText = b.getText();
        String cText = c.getText();
        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }

    void win(JButton a, JButton b, JButton c){

        status.setText("Congratulation, " + a.getText() + " won!");
        if(a.getText().equals("X")) status.setForeground(xColor);
        else status.setForeground(oColor);

        // disable all the buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }

        if(a.getText().equals("X")) {
            a.setBackground(xColor);
            b.setBackground(xColor);
            c.setBackground(xColor);
        }
        else {
            a.setBackground(oColor);
            b.setBackground(oColor);
            c.setBackground(oColor);
        }


    }

    static void main(String[] args) {
        new TicTacToe();
    }
}
