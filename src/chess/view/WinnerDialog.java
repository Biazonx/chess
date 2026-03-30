package chess.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import chess.model.PieceColor;

public class WinnerDialog extends JDialog {
    private static final long serialVersionUID = 1L;

    public WinnerDialog(ChessView parentView, PieceColor winner) {
        super(parentView, "Winner", true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 260);
        setLocationRelativeTo(parentView);
        getContentPane().setLayout(new BorderLayout());

        JPanel contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPanel.setLayout(null);
        getContentPane().add(contentPanel, BorderLayout.CENTER);

        JLabel winnerLabel = new JLabel(winner.getDisplayName() + " wins!");
        winnerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        winnerLabel.setFont(new Font("Tahoma", Font.PLAIN, 23));
        winnerLabel.setBounds(50, 45, 350, 60);
        contentPanel.add(winnerLabel);

        JButton restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Tahoma", Font.PLAIN, 16));
        restartButton.setBounds(160, 125, 120, 35);
        restartButton.addActionListener(event -> {
            parentView.restartGame();
            dispose();
        });
        contentPanel.add(restartButton);

        JPanel buttonPane = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);
    }
}