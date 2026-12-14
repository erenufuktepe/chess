package model;

import model.enums.MoveType;
import model.pieces.Piece;

import java.util.Objects;

public class Move {
    private final Position from;
    private final Position to;
    private final Piece capturedPiece;
    private final MoveType type;

    public Move(Position from, Position to, Piece capturedPiece) {
        this(from, to, capturedPiece, MoveType.NORMAL);
    }

    public Move(Position from, Position to, Piece capturedPiece, MoveType type) {
        this.from = from;
        this.to = to;
        this.capturedPiece = capturedPiece;
        this.type = type;
    }

    public Position getFrom() {
        return this.from;
    }

    public Position getTo() {
        return this.to;
    }

    public Piece getCapturedPiece() {
        return this.capturedPiece;
    }

    public MoveType getType() {
        return this.type;
    }

    public boolean isPromotion() {
        return type == MoveType.PROMOTION;
    }

    public boolean isEnPassant() {
        return type == MoveType.EN_PASSANT;
    }

    public boolean isCastling() {
        return type == MoveType.CASTLING;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Move move && move.from.equals(from) && move.to.equals(to) && move.type == type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, type);
    }

    @Override
    public String toString() {
        return type + " " + from + " -> " + to;
    }
}
