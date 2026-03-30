package chess.controller;

import chess.model.Board;
import chess.model.InvalidMoveException;
import chess.model.Piece;
import chess.model.PieceColor;

public class ChessController {
    private Board board;
    private PieceColor currentPlayer;

    public ChessController() {
        restartGame();
    }

    public Board getBoard() {
        return board;
    }

    public PieceColor getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean canSelect(int row, int column) {
        Piece piece = board.getPiece(row, column);
        return piece != null && piece.getColor() == currentPlayer;
    }

    public boolean[][] getValidMoves(int row, int column) {
        boolean[][] validMoves = new boolean[8][8];

        if (!canSelect(row, column)) {
            return validMoves;
        }

        Piece piece = board.getPiece(row, column);
        for (int targetRow = 0; targetRow < 8; targetRow++) {
            for (int targetColumn = 0; targetColumn < 8; targetColumn++) {
                validMoves[targetRow][targetColumn] = piece.canMove(targetRow, targetColumn, board);
            }
        }

        return validMoves;
    }

    public void movePiece(int sourceRow, int sourceColumn, int targetRow, int targetColumn) throws InvalidMoveException {
        Piece selectedPiece = board.getPiece(sourceRow, sourceColumn);

        if (selectedPiece == null) {
            throw new InvalidMoveException("There is no piece on the selected square.");
        }

        if (selectedPiece.getColor() != currentPlayer) {
            throw new InvalidMoveException("It is " + currentPlayer.getDisplayName() + "'s turn.");
        }

        board.movePiece(toChessNotation(sourceRow, sourceColumn), toChessNotation(targetRow, targetColumn));

        if (!board.isKingCaptured()) {
            currentPlayer = currentPlayer.opposite();
        }
    }

    public PieceColor getWinner() {
        return board.getWinner();
    }

    public String getStatusText() {
        return "Chess";
    }

    public void restartGame() {
        board = new Board();
        currentPlayer = PieceColor.WHITE;
    }

    private String toChessNotation(int row, int column) {
        char file = (char) ('a' + column);
        int rank = 8 - row;
        return "" + file + rank;
    }
}