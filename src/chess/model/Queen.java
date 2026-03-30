package chess.model;

public class Queen extends Piece {
    public Queen(PieceColor color, int row, int column) {
        super(color, row, column);
    }

    @Override
    public boolean canMove(int targetRow, int targetColumn, Board board) {
        return new Rook(color, row, column).canMove(targetRow, targetColumn, board)
                || new Bishop(color, row, column).canMove(targetRow, targetColumn, board);
    }

    @Override
    public String toString() {
        return color == PieceColor.WHITE ? "Q" : "q";
    }
}