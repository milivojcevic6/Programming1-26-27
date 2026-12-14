import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    // fields
    int i,j;
    TicTacToe game;
    // contructor
    public ButtonPressed(TicTacToe game, int i, int j) {
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // get the source
        JButton button = (JButton) e.getSource();

        if(button == (game.newGame)){
            game.frame.dispose();
            new TicTacToe();
            return;
        }

        // display current sign
        button.setText(game.currentSign);
        button.setFont(game.font);

        // change status and current sign
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setForeground(game.oColor);
        }else {
            game.currentSign = "X";
            game.status.setForeground(game.xColor);
        }

        // change status
        game.status.setText(game.currentSign + " turn");

        // disable button after first click
        button.setEnabled(false);


        // check if game is finished after each click
        game.chekForWinner();
        //System.out.println("Clicked ("+i+","+j+")");
    }
}
