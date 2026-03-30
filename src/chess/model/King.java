package chess.model;

public class King extends Piece {
    public King(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            return false;
        }

        int rowDifference = Math.abs(targetRow - row);
        int columnDifference = Math.abs(targetColumn - column);

        if (rowDifference <= 1 && columnDifference <= 1) {
            return isEnemyOrEmpty(board.getPiece(targetRow, targetColumn));
        }

        return false;
    }

    @Override
    public String toString() {
        return color == PieceColor.WHITE ? "K" : "k";
    }
}