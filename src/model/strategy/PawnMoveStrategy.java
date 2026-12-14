package model.strategy;

import model.Board;
import model.Move;
import model.Position;
import model.enums.MoveType;
import model.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class PawnMoveStrategy extends BaseMoveStrategy {

    @Override
    public List<Move> getCandidateMoves(Position currentPosition, Board board, Piece piece) {
        List<Move> moves = new ArrayList<>();
        int direction = piece.isWhite() ? -1 : 1;
        int startRow = piece.isWhite() ? 6 : 1;
        int finalRow = piece.isWhite() ? 0 : 7;

        Position oneStep = currentPosition.offset(direction, 0);
        if (oneStep.isOnBoard() && board.isEmpty(oneStep)) {
            moves.add(new Move(currentPosition, oneStep, null, advanceType(oneStep, finalRow)));

            Position twoSteps = currentPosition.offset(2 * direction, 0);
            if (currentPosition.getRow() == startRow && board.isEmpty(twoSteps)) {
                moves.add(new Move(currentPosition, twoSteps, null, MoveType.DOUBLE_PAWN_PUSH));
            }
        }

        for (int columnOffset : new int[]{-1, 1}) {
            Position diagonal = currentPosition.offset(direction, columnOffset);
            if (!diagonal.isOnBoard()) {
                continue;
            }
            Piece target = board.getPieceAt(diagonal);
            if (isEnemy(target, piece)) {
                moves.add(new Move(currentPosition, diagonal, target, advanceType(diagonal, finalRow)));
            } else if (target == null) {
                addEnPassant(moves, currentPosition, diagonal, board, piece);
            }
        }
        return moves;
    }

    private MoveType advanceType(Position destination, int finalRow) {
        return destination.getRow() == finalRow ? MoveType.PROMOTION : MoveType.NORMAL;
    }

    private void addEnPassant(List<Move> moves, Position from, Position diagonal, Board board, Piece pawn) {
        Move lastMove = board.getLastMove();
        if (lastMove == null || lastMove.getType() != MoveType.DOUBLE_PAWN_PUSH) {
            return;
        }
        Position passedPawn = new Position(from.getRow(), diagonal.getColumn());
        Piece captured = board.getPieceAt(passedPawn);
        if (lastMove.getTo().equals(passedPawn) && isEnemy(captured, pawn)) {
            moves.add(new Move(from, diagonal, captured, MoveType.EN_PASSANT));
        }
    }
}
