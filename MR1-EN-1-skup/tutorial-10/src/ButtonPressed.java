import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    // field
    TicTacToe game;
    int i,j;

    // constructor
    public ButtonPressed(TicTacToe game, int i, int j) {
        this.game = game;
        this.i = i;
        this.j = j;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("CLICKED (" + i+ ","+j+")");
        // get source that was clicked
        JButton button = (JButton) e.getSource();

        // new game button
        if(button == game.newGame){
            game.frame.dispose();
            new TicTacToe();
        }

        // change text of button to currentSign
        button.setText(game.currentSign);
        button.setFont(game.font);

        // if statement
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setForeground(game.oColor);
        }else{
            game.currentSign = "X";
            game.status.setForeground(game.xColor);
        }

        // change text of status
        game.status.setText(game.currentSign + " turn");

        // disable button after one click
        button.setEnabled(false);

        // check for winner after each click
        game.checkForWinner();



    }
}
