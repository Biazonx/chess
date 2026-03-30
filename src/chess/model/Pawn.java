package chess.model;

public class Pawn extends Piece {
    public Pawn(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            return false;
        }

        int direction = color == PieceColor.WHITE ? -1 : 1;
        int startRow = color == PieceColor.WHITE ? 6 : 1;
        int rowDifference = targetRow - row;
        int columnDifference = Math.abs(targetColumn - column);
        Piece target = board.getPiece(targetRow, targetColumn);

        if (columnDifference == 0) {
            if (target != null) {
                return false;
            }

            if (rowDifference == direction) {
                return true;
            }

            if (row == startRow && rowDifference == 2 * direction) {
                return board.getPiece(row + direction, column) == null;
            }
        } else if (columnDifference == 1 && rowDifference == direction) {
            return target != null && target.getColor() != color;
        }

        return false;
    }

    @Override
    public String toString() {
        return color == PieceColor.WHITE ? "P" : "p";
    }
}