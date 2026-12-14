package model.state;

import model.pieces.Piece;

public interface GameState {

    boolean isWhiteTurn();

    GameState next();

    default boolean canSelect(Piece piece) {
        return piece != null && piece.isWhite() == isWhiteTurn();
    }

}
