package game.pieces;

import game.Board;
import game.Player;

public abstract class Piece {

    protected Player owner;
    protected int row;
    protected int col;

    public Piece(Player owner, int row, int col) {
        this.owner = owner;
        this.row = row;
        this.col = col;
    }

    // Each piece defines its own movement rules
    public abstract boolean isValidMove(Board board, int newRow, int newCol);

    // Shared getters
    public Player getOwner() {
        return owner;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    // Shared setter for movement
    public void setPosition(int newRow, int newCol) {
        this.row = newRow;
        this.col = newCol;
    }
}
