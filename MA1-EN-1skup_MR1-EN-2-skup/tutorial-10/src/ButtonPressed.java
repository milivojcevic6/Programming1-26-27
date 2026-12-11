import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    int i;
    int j;
    TicTacToe game;

    public ButtonPressed(TicTacToe game, int i, int j) {
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // get source
        JButton button = (JButton) e.getSource();
        System.out.println("Coordinates: " + i +","+j);

        button.setText(game.currentSign);
        button.setEnabled(false);

        // check what current sign is and change it after we set text of a button
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setForeground(game.oColor);
        }else {
            game.currentSign = "X";
            game.status.setForeground(game.xColor);
        }

        game.status.setText(game.currentSign + " turn");

        // check if game is finished after each click
        game.checkWinner();




    }
}
