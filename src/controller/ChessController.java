package controller;

import model.Board;
import model.Move;
import model.Position;
import model.enums.GameStatus;
import model.enums.PieceType;
import model.state.GameState;
import model.state.WhiteTurnState;

import java.util.List;

public class ChessController {
    private final Board board;
    private GameState state = new WhiteTurnState();
    private GameStatus status;

    public ChessController() {
        this(Board.standard());
    }

    public ChessController(Board board) {
        this.board = board;
        updateStatus();
    }

    public List<Move> getLegalMoves(Position from) {
        if (status.isOver() || !state.canSelect(board.getPieceAt(from))) {
            return List.of();
        }
        return board.getLegalMoves(from);
    }

    public void makeMove(Move move, PieceType promotionType) {
        if (!getLegalMoves(move.getFrom()).contains(move)) {
            throw new IllegalArgumentException("Illegal move: " + move);
        }
        board.applyMove(move, promotionType);
        state = state.next();
        updateStatus();
    }

    private void updateStatus() {
        boolean white = state.isWhiteTurn();
        boolean inCheck = board.isInCheck(white);
        if (board.hasAnyLegalMove(white)) {
            status = inCheck ? GameStatus.CHECK : GameStatus.IN_PROGRESS;
        } else {
            status = inCheck ? GameStatus.CHECKMATE : GameStatus.STALEMATE;
        }
    }

    public Board getBoard() {
        return this.board;
    }

    public GameState getState() {
        return this.state;
    }

    public GameStatus getStatus() {
        return this.status;
    }
}
