package view;

import controller.ChessController;
import model.Move;
import model.Position;
import model.enums.GameStatus;
import model.enums.PieceType;
import model.pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Optional;

public class ChessPanel extends JPanel {
    private static final int SIZE = Position.BOARD_SIZE;
    private static final PieceType[] PROMOTION_CHOICES = {
            PieceType.QUEEN, PieceType.ROOK, PieceType.BISHOP, PieceType.KNIGHT
    };

    private final Square[][] squares = new Square[SIZE][SIZE];
    private final ChessController controller = new ChessController();
    private final PieceIcons icons = new PieceIcons(Square.SIZE);
    private final JLabel statusLabel = new JLabel();
    private List<Move> highlightedMoves = List.of();

    public ChessPanel() {
        setLayout(null);
        statusLabel.setBounds(Square.SIZE, 10, SIZE * Square.SIZE, 30);
        add(statusLabel);
        addSquares();
        render();
    }

    private void addSquares() {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                Color color = (row + column) % 2 == 0 ? Color.WHITE : Color.DARK_GRAY;
                Square square = new Square(new Position(row, column), color);
                square.addActionListener(event -> onSquareClick(square.getPosition()));
                squares[row][column] = square;
                add(square);
            }
        }
    }

    private void onSquareClick(Position clicked) {
        Optional<Move> move = highlightedMoves.stream()
                .filter(candidate -> candidate.getTo().equals(clicked))
                .findFirst();

        if (move.isPresent()) {
            play(move.get());
        } else {
            highlightedMoves = controller.getLegalMoves(clicked);
        }
        render();
    }

    private void play(Move move) {
        PieceType promotion = move.isPromotion() ? askPromotion() : null;
        controller.makeMove(move, promotion);
        highlightedMoves = List.of();
        if (controller.getStatus().isOver()) {
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, describeStatus()));
        }
    }

    private PieceType askPromotion() {
        int choice = JOptionPane.showOptionDialog(this, "Promote pawn to:", "Promotion",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, PROMOTION_CHOICES, PROMOTION_CHOICES[0]);
        return choice < 0 ? PieceType.QUEEN : PROMOTION_CHOICES[choice];
    }

    private void render() {
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                Square square = squares[row][column];
                Piece piece = controller.getBoard().getPieceAt(square.getPosition());
                square.setIcon(piece == null ? null : icons.iconFor(piece));
                square.setHighlighted(isHighlighted(square.getPosition()));
            }
        }
        statusLabel.setText(describeStatus());
    }

    private boolean isHighlighted(Position position) {
        return highlightedMoves.stream().anyMatch(move -> move.getTo().equals(position));
    }

    private String describeStatus() {
        boolean whiteToMove = controller.getState().isWhiteTurn();
        String toMove = whiteToMove ? "White" : "Black";
        String other = whiteToMove ? "Black" : "White";
        GameStatus status = controller.getStatus();
        return switch (status) {
            case IN_PROGRESS -> toMove + " to move";
            case CHECK -> toMove + " to move - check!";
            case CHECKMATE -> "Checkmate - " + other + " wins";
            case STALEMATE -> "Stalemate - draw";
        };
    }
}
