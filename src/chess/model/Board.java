package chess.model;

public class Board {
    private final Piece[][] squares = new Piece[8][8];

    public Board() {
        initialize();
    }

    public final void initialize() {
        clearBoard();

        // Rooks
        squares[0][0] = new Rook(PieceColor.BLACK, 0, 0);
        squares[0][7] = new Rook(PieceColor.BLACK, 0, 7);
        squares[7][0] = new Rook(PieceColor.WHITE, 7, 0);
        squares[7][7] = new Rook(PieceColor.WHITE, 7, 7);

        // Knights
        squares[0][1] = new Knight(PieceColor.BLACK, 0, 1);
        squares[0][6] = new Knight(PieceColor.BLACK, 0, 6);
        squares[7][1] = new Knight(PieceColor.WHITE, 7, 1);
        squares[7][6] = new Knight(PieceColor.WHITE, 7, 6);

        // Bishops
        squares[0][2] = new Bishop(PieceColor.BLACK, 0, 2);
        squares[0][5] = new Bishop(PieceColor.BLACK, 0, 5);
        squares[7][2] = new Bishop(PieceColor.WHITE, 7, 2);
        squares[7][5] = new Bishop(PieceColor.WHITE, 7, 5);

        // Queens
        squares[0][3] = new Queen(PieceColor.BLACK, 0, 3);
        squares[7][3] = new Queen(PieceColor.WHITE, 7, 3);

        // Kings
        squares[0][4] = new King(PieceColor.BLACK, 0, 4);
        squares[7][4] = new King(PieceColor.WHITE, 7, 4);

        // Pawns
        for (int column = 0; column < 8; column++) {
            squares[1][column] = new Pawn(PieceColor.BLACK, 1, column);
            squares[6][column] = new Pawn(PieceColor.WHITE, 6, column);
        }
    }

    private void clearBoard() {
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                squares[row][column] = null;
            }
        }
    }

    public void setPiece(int row, int column, Piece piece) {
        squares[row][column] = piece;
    }

    public Piece getPiece(int row, int column) {
        if (!isWithinBounds(row, column)) {
            return null;
        }

        return squares[row][column];
    }

    public boolean isWithinBounds(int row, int column) {
        return row >= 0 && row < 8 && column >= 0 && column < 8;
    }

    public void print() {
        for (int row = 0; row < 8; row++) {
            System.out.print((8 - row) + " ");
            for (int column = 0; column < 8; column++) {
                Piece piece = squares[row][column];
                System.out.print(piece == null ? "." : piece.toString());
                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
    }

    public void movePiece(String source, String target) throws InvalidMoveException {
        int[] sourceSquare = translateSquare(source);
        int[] targetSquare = translateSquare(target);
        Piece piece = getPiece(sourceSquare[0], sourceSquare[1]);

        if (piece == null) {
            throw new InvalidMoveException("There is no piece at " + source + ".");
        }

        piece.move(targetSquare[0], targetSquare[1], this);
    }

    private int[] translateSquare(String notation) throws InvalidMoveException {
        if (notation == null || notation.length() != 2) {
            throw new InvalidMoveException("Invalid square notation: " + notation);
        }

        int column = Character.toLowerCase(notation.charAt(0)) - 'a';
        int row = 8 - Character.getNumericValue(notation.charAt(1));

        if (!isWithinBounds(row, column)) {
            throw new InvalidMoveException("Invalid square notation: " + notation);
        }

        return new int[] { row, column };
    }

    public boolean isKingCaptured() {
        return getWinner() != null;
    }

    public PieceColor getWinner() {
        boolean whiteKingExists = false;
        boolean blackKingExists = false;

        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                Piece piece = squares[row][column];
                if (piece instanceof King) {
                    if (piece.getColor() == PieceColor.WHITE) {
                        whiteKingExists = true;
                    } else {
                        blackKingExists = true;
                    }
                }
            }
        }

        if (!whiteKingExists) {
            return PieceColor.BLACK;
        }

        if (!blackKingExists) {
            return PieceColor.WHITE;
        }

        return null;
    }
}