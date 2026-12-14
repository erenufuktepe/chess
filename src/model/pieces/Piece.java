package model.pieces;

import model.Board;
import model.Move;
import model.Position;
import model.enums.PieceType;
import model.factory.PieceFactory;
import model.strategy.MoveStrategy;

import java.util.List;

public abstract class Piece {
    private final PieceType type;
    private final boolean isWhite;
    private final MoveStrategy moveStrategy;
    private boolean hasMoved;

    protected Piece(PieceType type, boolean isWhite, MoveStrategy moveStrategy) {
        this.type = type;
        this.isWhite = isWhite;
        this.moveStrategy = moveStrategy;
    }

    // Candidate moves ignore whether the own king is left in check; Board.getLegalMoves filters those.
    public List<Move> getCandidateMoves(Board board, Position from) {
        return moveStrategy.getCandidateMoves(from, board, this);
    }

    public PieceType getType() {
        return this.type;
    }

    public boolean isWhite() {
        return this.isWhite;
    }

    public boolean hasMoved() {
        return this.hasMoved;
    }

    public Piece setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
        return this;
    }

    public Piece copy() {
        return PieceFactory.createPiece(type, isWhite).setHasMoved(hasMoved);
    }
}
