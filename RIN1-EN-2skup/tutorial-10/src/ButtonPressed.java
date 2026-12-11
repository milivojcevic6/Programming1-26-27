import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    // fields
    TicTacToe game;
    int i;
    int j;
    public ButtonPressed(TicTacToe game, int i, int j) {
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        // set text of button to current sign
        button.setText(game.currentSign);
        // change font of button
        button.setFont(game.font);
        button.setFocusable(false);
        button.setEnabled(false); // disable button after the first click
        // update status and current sign after click
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setText(game.currentSign + " turn");
            game.status.setForeground(game.oColor);
        }else {
            game.currentSign = "X";
            game.status.setText(game.currentSign + " turn");
            game.status.setForeground(game.xColor);
        }

        // check if game is finished each time user clicks one of the grid buttons
        game.checkForWinner();

        //button.setBackground(Color.GREEN);

        System.out.println("Clicked (" + i + "," + j+ ")");
    }
}
