package model.pieces;

import model.enums.PieceType;
import model.strategy.KnightMoveStrategy;

public class Knight extends Piece {
    public Knight(boolean isWhite) {
        super(PieceType.KNIGHT, isWhite, new KnightMoveStrategy());
    }
}
