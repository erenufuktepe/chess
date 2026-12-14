package model.factory;

import model.enums.PieceType;
import model.pieces.*;

public class PieceFactory {

    public static Piece createPiece(PieceType pieceType, boolean isWhite) {
        return switch (pieceType) {
            case KING -> new King(isWhite);
            case BISHOP -> new Bishop(isWhite);
            case KNIGHT -> new Knight(isWhite);
            case PAWN -> new Pawn(isWhite);
            case QUEEN -> new Queen(isWhite);
            case ROOK -> new Rook(isWhite);
        };
    }

}
