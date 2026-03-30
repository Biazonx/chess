package chess.model;

public class Bishop extends Piece {
    public Bishop(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            return false;
        }

        if (Math.abs(targetRow - row) != Math.abs(targetColumn - column)) {
            return false;
        }

        int rowStep = Integer.compare(targetRow, row);
        int columnStep = Integer.compare(targetColumn, column);
        int currentRow = row + rowStep;
        int currentColumn = column + columnStep;

        while (currentRow != targetRow) {
            if (board.getPiece(currentRow, currentColumn) != null) {
                return false;
            }
            currentRow += rowStep;
            currentColumn += columnStep;
        }

        return isEnemyOrEmpty(board.getPiece(targetRow, targetColumn));
    }

    @Override
    public String toString() {
        return color == PieceColor.WHITE ? "B" : "b";
    }
}