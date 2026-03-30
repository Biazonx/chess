package chess.model;

public class Rook extends Piece {
    public Rook(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            return false;
        }

        if (row != targetRow && column != targetColumn) {
            return false;
        }

        int rowStep = Integer.compare(targetRow, row);
        int columnStep = Integer.compare(targetColumn, column);
        int currentRow = row + rowStep;
        int currentColumn = column + columnStep;

        while (currentRow != targetRow || currentColumn != targetColumn) {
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
        return color == PieceColor.WHITE ? "R" : "r";
    }
}