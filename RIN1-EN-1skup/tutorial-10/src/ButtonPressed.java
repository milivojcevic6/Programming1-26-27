import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    TicTacToe game;
    int i;
    int j;
    public ButtonPressed(TicTacToe game, int i, int j){
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource(); // this is exact button that was pressed

        button.setText(game.currentSign);
        button.setFont(game.font);
        button.setFocusable(false);
        button.setEnabled(false); // disable button after first click

        // we need to switch from X to O (or vice versa)
        if(game.currentSign.equals("X")) {
            game.currentSign = ("O");
            game.status.setForeground(game.oColor);
        }else{
            game.currentSign = ("X");
            game.status.setForeground(game.xColor);
        }

        // update status label
        game.status.setText(game.currentSign + " turn");

        // check if game is finished after each click
        game.checkForWinner();
        // for debugging purposes
        System.out.println(i + "," + j);


    }
}
