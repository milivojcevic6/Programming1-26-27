import javax.swing.*;
import java.awt.*;

public class TicTacToe {
    // fields
    JFrame frame;
    JButton [][] buttons = new JButton[3][3];
    Font font = new Font("Serif",  Font.BOLD, 40);
    Color xColor = new Color(0xC257C2);
    Color oColor = new Color(0x4FB948);
    String currentSign = "X";
    JLabel status;
    public TicTacToe(){
        frame = new JFrame("TicTacToe");
        frame.setSize(800,800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Grid panel
        JPanel grid = new JPanel(new GridLayout(3,3));
        //grid.setLayout(new GridLayout(3,3));
        // buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setBackground(Color.white);
                buttons[i][j].addActionListener(new ButtonPressed(this, i, j));
                buttons[i][j].setFont(font);
                buttons[i][j].setFocusable(false);
                grid.add(buttons[i][j]);
            }
        }

        frame.add(grid);
        // status bar
        status = new JLabel("X turn");
        status.setFont(font);
        status.setHorizontalAlignment(JLabel.CENTER);
        status.setBackground(new Color(0xCDD0EC));
        status.setForeground(xColor);
        // by default, a lot of swing components are transparent
        status.setOpaque(true);
        frame.add(status, BorderLayout.NORTH);

        // new game
        JButton newGame = new JButton("New Game");
        newGame.setFont(font);
        newGame.setBackground(new Color(0xCDD0EC));
        newGame.addActionListener((e) -> {
            frame.dispose();
            new TicTacToe();
        });
        frame.add(newGame, BorderLayout.SOUTH);

        // If you have Mac this must be last statement
        frame.setVisible(true);
    }

    static void main(String[] args) throws Exception{
        // only needed for Mac to make it look the same
        //UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        new TicTacToe();
    }

    public void checkWinner() {
        // check if 3 in a row
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[i][0],buttons[i][1],buttons[i][2])){
                win(buttons[i][0],buttons[i][1],buttons[i][2]);
                return;
            }
        }
        // check if 3 in a col
        for (int i = 0; i < 3; i++) {
            if(threeEqual(buttons[0][i],buttons[1][i],buttons[2][i])){
                win(buttons[0][i],buttons[1][i],buttons[2][i]);
                return;
            }
        }
        // check if 3 on a diagonal
        if(threeEqual(buttons[0][0],buttons[1][1],buttons[2][2])){
            win(buttons[0][0],buttons[1][1],buttons[2][2]);
            return;
        }else if(threeEqual(buttons[2][0],buttons[1][1],buttons[0][2])){
            win(buttons[2][0],buttons[1][1],buttons[0][2]);
            return;
        }

        // check if all buttons are pressed and we did not find a winner
        boolean isDraw = true;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if(buttons[i][j].isEnabled()) {
                    isDraw = false;
                    break;
                }
            }
        }


        if(isDraw) {
            status.setText("DRAW!");
            status.setForeground(Color.black);
        }


    }

    void win(JButton a, JButton b, JButton c) {
        status.setText("Congratulations, " + a.getText() + " won!");
        JOptionPane.showMessageDialog(frame,"Congratulations, " + a.getText() + " won!" );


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
