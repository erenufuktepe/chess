package model;

import model.enums.PieceType;
import model.pieces.Piece;

// Searches outward from the target square instead of generating enemy moves,
// so it never recurses into castling rules and sees pawn attacks on empty squares.
public class AttackDetector {
    private final Board board;

    public AttackDetector(Board board) {
        this.board = board;
    }

    public boolean isAttacked(Position target, boolean byWhite) {
        return isAttackedByPawn(target, byWhite)
                || isAttackedByStep(target, byWhite, Directions.KNIGHT, PieceType.KNIGHT)
                || isAttackedByStep(target, byWhite, Directions.ALL, PieceType.KING)
                || isAttackedBySlide(target, byWhite, Directions.STRAIGHT, PieceType.ROOK)
                || isAttackedBySlide(target, byWhite, Directions.DIAGONAL, PieceType.BISHOP);
    }

    private boolean isAttackedByPawn(Position target, boolean byWhite) {
        // White pawns move up (row - 1), so a white attacker sits one row below the target.
        int pawnRowOffset = byWhite ? 1 : -1;
        return isPieceAt(target.offset(pawnRowOffset, -1), byWhite, PieceType.PAWN)
                || isPieceAt(target.offset(pawnRowOffset, 1), byWhite, PieceType.PAWN);
    }

    private boolean isAttackedByStep(Position target, boolean byWhite, int[][] offsets, PieceType type) {
        for (int[] offset : offsets) {
            if (isPieceAt(target.offset(offset[0], offset[1]), byWhite, type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isAttackedBySlide(Position target, boolean byWhite, int[][] directions, PieceType slider) {
        for (int[] direction : directions) {
            Position current = target.offset(direction[0], direction[1]);
            while (current.isOnBoard() && board.isEmpty(current)) {
                current = current.offset(direction[0], direction[1]);
            }
            if (isPieceAt(current, byWhite, slider) || isPieceAt(current, byWhite, PieceType.QUEEN)) {
                return true;
            }
        }
        return false;
    }

    private boolean isPieceAt(Position position, boolean white, PieceType type) {
        if (!position.isOnBoard()) {
            return false;
        }
        Piece piece = board.getPieceAt(position);
        return piece != null && piece.isWhite() == white && piece.getType() == type;
    }
}
