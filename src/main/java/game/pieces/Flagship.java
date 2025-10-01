package game.pieces;

import game.Board;
import game.Player;

public class Flagship extends Piece {

    public Flagship(Player owner, int row, int col) {
        super(owner, row, col);
    }

    @Override
    public boolean isValidMove(Board board, int newRow, int newCol) {
        // Must stay inside the board
        if (!board.isInsideBoard(newRow, newCol)) {
            return false;
        }

        // Movement rule: one step in any direction
        int rowDiff = Math.abs(newRow - row);
        int colDiff = Math.abs(newCol - col);

        // Flagship can move 1 square max in both directions
        if (rowDiff <= 1 && colDiff <= 1 && !(rowDiff == 0 && colDiff == 0)) {
            // Optional: check if destination is empty or occupied by opponent
            Piece target = board.getPiece(newRow, newCol);
            return (target == null || target.getOwner() != this.owner);
        }

        return false;
    }
}
