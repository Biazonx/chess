package chess.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import chess.controller.ChessController;
import chess.model.Bishop;
import chess.model.Board;
import chess.model.InvalidMoveException;
import chess.model.King;
import chess.model.Knight;
import chess.model.Pawn;
import chess.model.Piece;
import chess.model.PieceColor;
import chess.model.Queen;
import chess.model.Rook;

public class ChessView extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Color LIGHT_SQUARE = new Color(235, 235, 208);
    private static final Color DARK_SQUARE = new Color(119, 148, 85);
    private static final Color SELECTED_SQUARE = new Color(30, 144, 235);
    private static final Color MOVE_HIGHLIGHT = new Color(186, 202, 68);
    private static final Color CAPTURE_HIGHLIGHT = new Color(224, 122, 95);

    private static final int KING = 0;
    private static final int QUEEN = 1;
    private static final int ROOK = 2;
    private static final int BISHOP = 3;
    private static final int KNIGHT = 4;
    private static final int PAWN = 5;

    private final ChessController controller;
    private final JPanel[][] squares = new JPanel[8][8];
    private final ImageIcon[][] pieceImages = new ImageIcon[2][6];

    private Clip backgroundMusic;
    private int selectedRow = -1;
    private int selectedColumn = -1;

    public ChessView(ChessController controller) {
        this.controller = controller;
        loadPieceImages();
        initializeWindow();
        updateBoard();
        updateWindowTitle();
        startBackgroundMusic();
    }

    private void initializeWindow() {
        setTitle("Chess");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 8));
        setSize(800, 800);
        setLocationRelativeTo(null);

        try {
            setIconImage(new ImageIcon(getClass().getResource("/chess_icon.png")).getImage());
        } catch (Exception exception) {
            System.out.println("Could not load icon: " + exception.getMessage());
        }

        createBoard();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                stopBackgroundMusic();
            }
        });
    }

    private void createBoard() {
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                final int currentRow = row;
                final int currentColumn = column;

                JPanel square = new JPanel(new BorderLayout());
                square.setBackground(getSquareColor(row, column));
                square.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent event) {
                        handleSquareClick(currentRow, currentColumn);
                    }
                });

                squares[row][column] = square;
                add(square);
            }
        }
    }

    private void handleSquareClick(int row, int column) {
        if (selectedRow == -1) {
            if (controller.canSelect(row, column)) {
                selectedRow = row;
                selectedColumn = column;
                updateBoard();
            }
            return;
        }

        if (row == selectedRow && column == selectedColumn) {
            resetSelection();
            updateBoard();
            return;
        }

        if (controller.canSelect(row, column)) {
            selectedRow = row;
            selectedColumn = column;
            updateBoard();
            return;
        }

        try {
            controller.movePiece(selectedRow, selectedColumn, row, column);
            resetSelection();
            updateBoard();

            PieceColor winner = controller.getWinner();
            if (winner != null) {
                showWinnerDialog(winner);
            } else {
                updateWindowTitle();
            }
        } catch (InvalidMoveException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(), "Invalid Move", JOptionPane.ERROR_MESSAGE);
            resetSelection();
            updateBoard();
        }
    }

    public void restartGame() {
        controller.restartGame();
        resetSelection();
        updateBoard();
        updateWindowTitle();
        setVisible(true);
        toFront();
    }

    private void resetSelection() {
        selectedRow = -1;
        selectedColumn = -1;
    }

    private void updateWindowTitle() {
        setTitle(controller.getStatusText());
    }

    private void updateBoard() {
        Board board = controller.getBoard();
        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                JPanel square = squares[row][column];
                square.removeAll();

                Piece piece = board.getPiece(row, column);
                if (piece != null) {
                    square.add(createPieceLabel(piece), BorderLayout.CENTER);
                }

                square.setBackground(getSquareColor(row, column));
                square.revalidate();
                square.repaint();
            }
        }

        highlightValidMoves();
    }

    private void highlightValidMoves() {
        if (selectedRow == -1 || selectedColumn == -1) {
            return;
        }

        boolean[][] validMoves = controller.getValidMoves(selectedRow, selectedColumn);
        Board board = controller.getBoard();

        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                if (validMoves[row][column]) {
                    Piece targetPiece = board.getPiece(row, column);
                    squares[row][column].setBackground(targetPiece == null ? MOVE_HIGHLIGHT : CAPTURE_HIGHLIGHT);
                }
            }
        }

        squares[selectedRow][selectedColumn].setBackground(SELECTED_SQUARE);
    }

    private JLabel createPieceLabel(Piece piece) {
        JLabel label = new JLabel(getPieceImage(piece));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }

    private Color getSquareColor(int row, int column) {
        return (row + column) % 2 == 0 ? LIGHT_SQUARE : DARK_SQUARE;
    }

    private void showWinnerDialog(PieceColor winner) {
        WinnerDialog dialog = new WinnerDialog(this, winner);
        dialog.setVisible(true);
        updateWindowTitle();
    }

    private void loadPieceImages() {
        pieceImages[0][KING] = loadImage("king-w.png");
        pieceImages[0][QUEEN] = loadImage("queen-w.png");
        pieceImages[0][ROOK] = loadImage("rook-w.png");
        pieceImages[0][BISHOP] = loadImage("bishop-w.png");
        pieceImages[0][KNIGHT] = loadImage("knight-w.png");
        pieceImages[0][PAWN] = loadImage("pawn-w.png");

        pieceImages[1][KING] = loadImage("king-b.png");
        pieceImages[1][QUEEN] = loadImage("queen-b.png");
        pieceImages[1][ROOK] = loadImage("rook-b.png");
        pieceImages[1][BISHOP] = loadImage("bishop-b.png");
        pieceImages[1][KNIGHT] = loadImage("knight-b.png");
        pieceImages[1][PAWN] = loadImage("pawn-b.png");
    }

    private ImageIcon loadImage(String fileName) {
        try {
            return new ImageIcon(getClass().getResource("/" + fileName));
        } catch (Exception exception) {
            System.err.println("Could not load image: " + fileName);
            return null;
        }
    }

    private ImageIcon getPieceImage(Piece piece) {
        int colorIndex = piece.getColor() == PieceColor.WHITE ? 0 : 1;
        int pieceType = -1;

        if (piece instanceof King) {
            pieceType = KING;
        } else if (piece instanceof Queen) {
            pieceType = QUEEN;
        } else if (piece instanceof Rook) {
            pieceType = ROOK;
        } else if (piece instanceof Bishop) {
            pieceType = BISHOP;
        } else if (piece instanceof Knight) {
            pieceType = KNIGHT;
        } else if (piece instanceof Pawn) {
            pieceType = PAWN;
        }

        return pieceImages[colorIndex][pieceType];
    }

    private void startBackgroundMusic() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(getClass().getResource("/chess_music.wav"));
            backgroundMusic = AudioSystem.getClip();
            backgroundMusic.open(audioInputStream);
            backgroundMusic.loop(Clip.LOOP_CONTINUOUSLY);

            FloatControl gainControl = (FloatControl) backgroundMusic.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-15f);
        } catch (Exception exception) {
            System.out.println("Could not play the music: " + exception.getMessage());
        }
    }

    private void stopBackgroundMusic() {
        if (backgroundMusic != null) {
            backgroundMusic.stop();
            backgroundMusic.close();
        }
    }
}