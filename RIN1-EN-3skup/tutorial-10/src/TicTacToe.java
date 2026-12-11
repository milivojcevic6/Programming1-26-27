import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    // fields
    JFrame frame;
    JButton [][] buttons = new JButton[3][3];
    Font font = new Font("Serif", Font.BOLD, 40);
    Color xColor = new Color(0xF66D6D);
    Color oColor = new Color(0x7AC983);
    String currentSign = "X";
    JLabel status;
    public TicTacToe(){
        frame = new JFrame("TicTacToe");
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        // create playing panel (grid)
        JPanel center = new JPanel(new GridLayout(3,3));
        //center.setLayout(new GridLayout(3,3));
        frame.add(center);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                center.add(buttons[i][j]);
            }
        }

        // Add status at top
        status = new JLabel("X turn");
        status.setForeground(xColor);
        status.setFont(font);
        status.setBackground(new Color(0xCEF5EF));
        // by default many swing components are transparent
        status.setOpaque(true);
        status.setHorizontalAlignment(JLabel.CENTER);
        frame.add(status, BorderLayout.NORTH);
        // Add new game button at the bottom
        JButton newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(0xCEF5EF));
        newGame.addActionListener((e) -> {
            frame.dispose();
            new TicTacToe();
        });
        frame.add(newGame, BorderLayout.SOUTH);


        // set visible
        frame.setVisible(true);
    }

    void checkWinner(){
        // check if 3 in a row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i])){
                win(buttons[i]);
                return;
            }
        }
        // check if 3 in a col
        for (int i = 0; i < 3; i++) {
            JButton[] tmp = new JButton[]{buttons[0][i], buttons[1][i], buttons[2][i]};
            if(threeEqual(tmp)){
                win(tmp);
                return;
            }
        }

        // check if 3 on a diagonal
        JButton [] mainDiagonal = new JButton[]{buttons[0][0],buttons[1][1],buttons[2][2]};
        JButton [] crossDiagonal = new JButton[]{buttons[0][2],buttons[1][1],buttons[2][0]};

        if(threeEqual(mainDiagonal)){
            win(mainDiagonal);
            return;
        }
        if(threeEqual(crossDiagonal)){
            win(crossDiagonal);
            return;
        }

        // check if draw/tie
        boolean isTie = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].isEnabled()) {
                    isTie = false;
                    break;
                }
            }
        }

        if(isTie) {
            status.setText("Tie");
            status.setForeground(Color.BLACK);
        }
    }

    void win(JButton[] buttons) {
        status.setText(buttons[0].getText() + " won, congrats!");
        if(buttons[0].getText().equals("X")){
            status.setForeground(xColor);
            for (JButton b : buttons) b.setBackground(xColor);
        }else {
            status.setForeground(oColor);
            for (JButton b : buttons) b.setBackground(oColor);
        }

        // disable all the buttons after game has ended
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.buttons[i][j].setEnabled(false);
            }
        }
    }

    private boolean threeEqual(JButton[] buttons) {
        String aText = buttons[0].getText();
        String bText = buttons[1].getText();
        String cText = buttons[2].getText();

        return !aText.isEmpty() && aText.equals(bText) && bText.equals(cText);
    }

    static void main(String[] args) {
        new TicTacToe();
    }
}
