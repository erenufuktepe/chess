package model.pieces;

import model.enums.PieceType;
import model.strategy.KingMoveStrategy;

public class King extends Piece {
    public King(boolean isWhite) {
        super(PieceType.KING, isWhite, new KingMoveStrategy());
    }
}
