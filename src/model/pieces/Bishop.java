package model.pieces;

import model.enums.PieceType;
import model.strategy.BishopMoveStrategy;

public class Bishop extends Piece {
    public Bishop(boolean isWhite) {
        super(PieceType.BISHOP, isWhite, new BishopMoveStrategy());
    }
}
