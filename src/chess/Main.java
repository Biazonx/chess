package chess;

import javax.swing.SwingUtilities;

import chess.controller.ChessController;
import chess.view.ChessView;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChessController controller = new ChessController();
            ChessView view = new ChessView(controller);
            view.setVisible(true);
        });
    }
}