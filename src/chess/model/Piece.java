package chess.model;

public abstract class Piece {
    protected final PieceColor color;
    protected int row;
    protected int column;

    protected Piece(PieceColor color, int row, int column) {
        this.color = color;
        this.row = row;
        this.column = column;
    }

    public PieceColor getColor() {
        return color;
    }

    public abstract boolean canMove(int targetRow, int targetColumn, Board board);

    public void move(int targetRow, int targetColumn, Board board) throws InvalidMoveException {
        if (!board.isWithinBounds(targetRow, targetColumn)) {
            throw new InvalidMoveException("Target square is outside the board.");
        }

        if (row == targetRow && column == targetColumn) {
            throw new InvalidMoveException("Choose a different destination square.");
        }

        if (!canMove(targetRow, targetColumn, board)) {
            throw new InvalidMoveException("Invalid move for " + getClass().getSimpleName() + ".");
        }

        board.setPiece(targetRow, targetColumn, this);
        board.setPiece(row, column, null);
        row = targetRow;
        column = targetColumn;
    }

    protected boolean isEnemyOrEmpty(Piece target) {
        return target == null || target.getColor() != color;
    }

    @Override
    public abstract String toString();
}