package chess.model;

public class Knight extends Piece {
    public Knight(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            return false;
        }

        int rowDifference = Math.abs(targetRow - row);
        int columnDifference = Math.abs(targetColumn - column);
        boolean isLShapedMove = (rowDifference == 2 && columnDifference == 1)
                || (rowDifference == 1 && columnDifference == 2);

        if (!isLShapedMove) {
            return false;
        }

        return isEnemyOrEmpty(board.getPiece(targetRow, targetColumn));
    }

    @Override
    public String toString() {
        return color == PieceColor.WHITE ? "N" : "n";
    }
}