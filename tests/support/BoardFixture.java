package support;

import model.Board;
import model.Move;
import model.Position;
import model.enums.PieceType;
import model.factory.PieceFactory;
import model.pieces.Piece;

import java.util.List;

// Builds boards from algebraic squares ("e4") so tests read like chess notation.
public class BoardFixture {
    public static final boolean WHITE = true;
    public static final boolean BLACK = false;

    private final Board board;

    private BoardFixture(Board board) {
        this.board = board;
    }

    public static BoardFixture empty() {
        return new BoardFixture(Board.empty());
    }

    public static BoardFixture standard() {
        return new BoardFixture(Board.standard());
    }

    public static Position at(String square) {
        int column = square.charAt(0) - 'a';
        int rank = square.charAt(1) - '0';
        return new Position(Position.BOARD_SIZE - rank, column);
    }

    public BoardFixture place(String square, PieceType type, boolean isWhite) {
        board.setPieceAt(at(square), PieceFactory.createPiece(type, isWhite));
        return this;
    }

    public BoardFixture placeMoved(String square, PieceType type, boolean isWhite) {
        board.setPieceAt(at(square), PieceFactory.createPiece(type, isWhite).setHasMoved(true));
        return this;
    }

    public BoardFixture play(String from, String to) {
        board.applyMove(findMove(board, from, to), PieceType.QUEEN);
        return this;
    }

    public Board build() {
        return board;
    }

    public Piece pieceAt(String square) {
        return board.getPieceAt(at(square));
    }

    public static Move findMove(Board board, String from, String to) {
        return board.getLegalMoves(at(from)).stream()
                .filter(move -> move.getTo().equals(at(to)))
                .findFirst()
                .orElseThrow(() -> new AssertionError("No legal move " + from + "-" + to));
    }

    public static List<Position> destinations(List<Move> moves) {
        return moves.stream().map(Move::getTo).toList();
    }

    public static List<Position> squares(String... squares) {
        return java.util.Arrays.stream(squares).map(BoardFixture::at).toList();
    }
}
