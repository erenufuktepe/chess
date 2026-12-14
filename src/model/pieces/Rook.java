package model.pieces;

import model.enums.PieceType;
import model.strategy.RookMoveStrategy;

public class Rook extends Piece {
    public Rook(boolean isWhite) {
        super(PieceType.ROOK, isWhite, new RookMoveStrategy());
    }
}
