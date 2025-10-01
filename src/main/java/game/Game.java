package game;

import game.pieces.Attacker;
import game.pieces.Escort;
import game.pieces.Flagship;
import game.pieces.Piece;

public class Game {

    private Board board;
    private Player gold;
    private Player silver;
    private Player currentPlayer;
    private boolean gameOver;
    private int movesLeft;
    private boolean captureOnly;

    public Game() {
        board = new Board();
        gold = new Player("Gold");
        silver = new Player("Silver");
        currentPlayer = gold;
        gameOver = false;

        setupPieces();
        startTurn();
    }

    private void setupPieces() {
        // Place flagship
        board.placePiece(new Flagship(gold, 5, 5), 5, 5);

        // Place escorts (gold pieces)
        int[][] escortPositions = {
                // Top row
                {4,7},{5,7},{6,7},
                // Bottom row
                {4,3},{5,3},{6,3},
                // Left column
                {3,6},{3,5},{3,4},
                // Right column
                {7,6},{7,5},{7,4}
        };
        for (int[] pos : escortPositions) {
            board.placePiece(new Escort(gold, pos[0], pos[1]), pos[0], pos[1]);
        }

        // Place attackers (silver pieces)
        int[][] attackerPositions = {
                // Top row
                {3,9},{4,9},{5,9},{6,9},{7,9},
                // Bottom row
                {3,1},{4,1},{5,1},{6,1},{7,1},
                // Left column
                {1,7},{1,6},{1,5},{1,4},{1,3},
                // Right column
                {9,7},{9,6},{9,5},{9,4},{9,3}
        };
        for (int[] pos : attackerPositions) {
            board.placePiece(new Attacker(silver, pos[0], pos[1]), pos[0], pos[1]);
        }
    }


    // Turn management
    private void startTurn() {
        movesLeft = 2;       // default = two moves
        captureOnly = false; // unless player chooses capture
    }

    public void chooseCaptureTurn() {
        movesLeft = 1;
        captureOnly = true;
    }

    private void endTurn() {
        checkWinConditions();
        if (!gameOver) {
            switchTurn();
            startTurn();
        }
    }



    // Making a move
    public void playTurn(int fromRow, int fromCol, int toRow, int toCol) {
        if (gameOver) {
            System.out.println("Game is already over.");
            return;
        }

        Piece piece = board.getPiece(fromRow, fromCol);

        if (piece == null || piece.getOwner() != currentPlayer) {
            System.out.println("Invalid move: no piece or wrong player.");
            return;
        }

        // Detect if this is a capture move
        Piece target = board.isInsideBoard(toRow, toCol) ? board.getPiece(toRow, toCol) : null;
        boolean isCaptureMove = (target != null) &&
                (target.getOwner() != piece.getOwner()) &&
                (Math.abs(toRow - fromRow) == 1) &&
                (Math.abs(toCol - fromCol) == 1);

        // Enforce capture round rules
        if (captureOnly && !isCaptureMove) {
            System.out.println("Invalid move: you declared a capture round but didn't capture.");
            return;
        }

        if (!captureOnly && isCaptureMove) {
            System.out.println("Invalid move: captures are only allowed in a capture round.");
            return;
        }

        // Special case: Flagship escape off board
        if (piece instanceof Flagship && !board.isInsideBoard(toRow, toCol)) {
            int rowDiff = Math.abs(toRow - fromRow);
            int colDiff = Math.abs(toCol - fromCol);
            if (rowDiff <= 1 && colDiff <= 1) {
                System.out.println("Gold wins! The flagship escaped!");
                gameOver = true;
                return;
            }
        }

        // Normal movement check
        if (piece.isValidMove(board, toRow, toCol)) {
            board.movePiece(fromRow, fromCol, toRow, toCol);

            // Flagship ends turn immediately
            if (piece instanceof Flagship) {
                movesLeft = 0;
            }
            // Capture round always ends after the capture
            else if (captureOnly) {
                movesLeft = 0;
            }
            // Otherwise: decrease moves left
            else {
                movesLeft--;
            }
        } else {
            System.out.println("Invalid move.");
            return;
        }

        // End of turn check
        if (movesLeft == 0) {
            checkWinConditions();
            if (!gameOver) {
                switchTurn();
                startTurn();
            }
        }
    }



    // Win conditions
    private void checkWinConditions() {
        // Find flagship position
        Flagship flagship = null;
        int fRow = -1, fCol = -1;
        for (int r = 0; r < 11; r++) {
            for (int c = 0; c < 11; c++) {
                Piece p = board.getPiece(r, c);
                if (p instanceof Flagship) {
                    flagship = (Flagship) p;
                    fRow = r;
                    fCol = c;
                    break;
                }
            }
        }

        // If no flagship --> captured
        if (flagship == null) {
            System.out.println("Silver wins! The flagship was captured!");
            gameOver = true;
            return;
        }

        // Check if surrounded on 4 sides
        int[][] directions = { {-1,0}, {1,0}, {0,-1}, {0,1} };
        boolean surrounded = true;

        for (int[] d : directions) {
            int nr = fRow + d[0];
            int nc = fCol + d[1];

            // If move goes off-board -> flagship can escape -> not surrounded
            if (!board.isInsideBoard(nr, nc)) {
                surrounded = false;
                break;
            }

            Piece target = board.getPiece(nr, nc);

            // If square is empty or has a friendly piece → not surrounded
            if (target == null || target.getOwner() == flagship.getOwner()) {
                surrounded = false;
                break;
            }
        }

        if (surrounded) {
            System.out.println("Silver wins! The flagship is surrounded!");
            gameOver = true;
        }
    }



    private void switchTurn() {
        currentPlayer = (currentPlayer == gold) ? silver : gold;
    }



    public Player getCurrentPlayer() {
        return currentPlayer;
    }



    public Board getBoard() {
        return board;
    }



    public boolean isGameOver() {
        return gameOver;
    }
}
