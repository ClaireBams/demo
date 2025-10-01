package game.pieces;

import game.Board;
import game.Player;

public class Attacker extends Piece {

    public Attacker(Player owner, int row, int col) {
        super(owner, row, col);
    }

    @Override
    public boolean isValidMove(Board board, int newRow, int newCol) {
        if (!board.isInsideBoard(newRow, newCol)) {
            return false;
        }

        Piece target = board.getPiece(newRow, newCol);

        // Normal rook-like move (non-capturing)
        if (target == null) {
            // Must move in a straight line (row or column same)
            if (row != newRow && col != newCol) {
                return false; // not orthogonal
            }

            // Check path blocking
            if (row == newRow) { // horizontal move
                int step = (newCol > col) ? 1 : -1;
                for (int c = col + step; c != newCol; c += step) {
                    if (board.getPiece(row, c) != null) {
                        return false; // blocked
                    }
                }
            } else { // vertical move
                int step = (newRow > row) ? 1 : -1;
                for (int r = row + step; r != newRow; r += step) {
                    if (board.getPiece(r, col) != null) {
                        return false; // blocked
                    }
                }
            }
            return true;
        }

        // Capturing move (enemy present)
        if (target.getOwner() != this.owner) {
            int rowDiff = Math.abs(newRow - row);
            int colDiff = Math.abs(newCol - col);

            // Must move exactly 1 step diagonally to capture
            return (rowDiff == 1 && colDiff == 1);
        }

        // Otherwise: own piece in target square
        return false;
    }
}
