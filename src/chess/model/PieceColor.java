package chess.model;

public enum PieceColor {
    WHITE("White"),
    BLACK("Black");

    private final String displayName;

    PieceColor(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public PieceColor opposite() {
        return this == WHITE ? BLACK : WHITE;
    }
}