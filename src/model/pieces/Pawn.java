package model.pieces;

import model.enums.PieceType;
import model.strategy.PawnMoveStrategy;

public class Pawn extends Piece {
    public Pawn(boolean isWhite) {
        super(PieceType.PAWN, isWhite, new PawnMoveStrategy());
    }
}
