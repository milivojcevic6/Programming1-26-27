import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    TicTacToe game;
    int i,j;
    public ButtonPressed(TicTacToe game, int i, int j) {
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        System.out.println("CLICKED ("+i+","+ j+")");

        // set current sign as text of button
        button.setText(game.currentSign);
        button.setFont(game.font);
        button.setFocusable(false);
        button.setEnabled(false); // disable button after one click
        // change the sign
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setForeground(game.oColor);
        }else{
            game.currentSign = "X";
            game.status.setForeground(game.xColor);
        }

        game.status.setText(game.currentSign + " turn");

        // check if game is finished after each click
        game.checkWinner();

    }
}
