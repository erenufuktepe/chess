package model.strategy;

import model.Board;
import model.Directions;
import model.Move;
import model.Position;
import model.enums.MoveType;
import model.enums.PieceType;
import model.pieces.Piece;

import java.util.List;

public class KingMoveStrategy extends BaseMoveStrategy {
    private static final int HOME_COLUMN = 4;

    @Override
    public List<Move> getCandidateMoves(Position currentPosition, Board board, Piece piece) {
        List<Move> moves = step(currentPosition, board, piece, Directions.ALL);
        if (canStartCastling(currentPosition, board, piece)) {
            addCastling(moves, currentPosition, board, piece, Position.BOARD_SIZE - 1);
            addCastling(moves, currentPosition, board, piece, 0);
        }
        return moves;
    }

    private boolean canStartCastling(Position from, Board board, Piece king) {
        int homeRow = king.isWhite() ? Position.BOARD_SIZE - 1 : 0;
        return !king.hasMoved()
                && from.equals(new Position(homeRow, HOME_COLUMN))
                && !board.isSquareAttacked(from, !king.isWhite());
    }

    private void addCastling(List<Move> moves, Position from, Board board, Piece king, int rookColumn) {
        Piece rook = board.getPieceAt(new Position(from.getRow(), rookColumn));
        if (rook == null || rook.getType() != PieceType.ROOK || rook.isWhite() != king.isWhite() || rook.hasMoved()) {
            return;
        }

        int step = rookColumn > from.getColumn() ? 1 : -1;
        for (int column = from.getColumn() + step; column != rookColumn; column += step) {
            if (!board.isEmpty(new Position(from.getRow(), column))) {
                return;
            }
        }
        // The king may not pass through or land on an attacked square.
        for (int distance = 1; distance <= 2; distance++) {
            if (board.isSquareAttacked(from.offset(0, step * distance), !king.isWhite())) {
                return;
            }
        }
        moves.add(new Move(from, from.offset(0, 2 * step), null, MoveType.CASTLING));
    }
}
