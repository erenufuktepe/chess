package model.pieces;

import model.enums.PieceType;
import model.strategy.QueenMoveStrategy;

public class Queen extends Piece {
    public Queen(boolean isWhite) {
        super(PieceType.QUEEN, isWhite, new QueenMoveStrategy());
    }
}
