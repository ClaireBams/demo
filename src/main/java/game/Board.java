package game;

import game.pieces.Piece;

public class Board {

    private Piece[][] grid = new Piece[11][11];

    public void placePiece(Piece piece, int row, int col) {
        grid[row][col] = piece;
    }

    public Piece getPiece(int row, int col) {
        return grid[row][col];
    }

    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        Piece piece = grid[fromRow][fromCol];
        if (piece != null) {
            grid[toRow][toCol] = piece;
            grid[fromRow][fromCol] = null;
            piece.setPosition(toRow, toCol);
        }
    }

    public boolean isInsideBoard(int row, int col) {
        return row >= 0 && row < 11 && col >= 0 && col < 11;
    }
}
