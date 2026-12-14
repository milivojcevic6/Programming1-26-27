import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonPressed implements ActionListener {
    int i;
    int j;
    TicTacToe game;
    public ButtonPressed(TicTacToe game,int i, int j) {
        this.i = i;
        this.j = j;
        this.game = game;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
//        if(e.getSource() == (game.newGame)) {
//            game.frame.dispose();
//            new TicTacToe();
//            return;
//        }

        System.out.println("Pressed: " + i + "," + j);
        // get the source
        JButton button = (JButton) e.getSource();
        // set the text of clicked button to current sign
        button.setText(game.currentSign);
        button.setFont(game.font);

        // change the player/sign
        if(game.currentSign.equals("X")){
            game.currentSign = "O";
            game.status.setForeground(game.oColor);
        }else {
            game.currentSign = "X";
            game.status.setForeground(game.xColor);
        }

        game.status.setText(game.currentSign + " turn");
        // disable button after first click
        button.setEnabled(false);

        game.checkForWinner();


    }
}
