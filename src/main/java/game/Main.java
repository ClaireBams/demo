package game;

import java.util.Scanner;
import game.pieces.Piece;
import game.pieces.Flagship;
import game.pieces.Escort;
import game.pieces.Attacker;

public class Main {

    public static void main(String[] args) {
        // Create a new game
        Game game = new Game();


        System.out.println("Current player " + game.getCurrentPlayer().getName());

        System.out.println("move flagship");
        game.playTurn(5, 5, 5, 6);  // move (5,5) to (5,6)


        System.out.println("Player turn" + game.getCurrentPlayer().getName() );

        System.out.println(" move an attacker");
        game.playTurn(3, 9, 4, 8);  // move (3,9) to (4,8)


        System.out.println("player turn " + game.getCurrentPlayer().getName() + "'s turn");

        // Check if game ended
        if (game.isGameOver()) {
            System.out.println("Game over!");
        } else {
            System.out.println("Game still ongoing");
        }
    }
}