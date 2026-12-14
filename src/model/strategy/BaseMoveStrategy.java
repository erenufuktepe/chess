package model.strategy;

import model.Board;
import model.Move;
import model.pieces.Piece;
import model.Position;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseMoveStrategy implements MoveStrategy {

    protected List<Move> slide(Position from, Board board, Piece piece, int[][] directions) {
        List<Move> moves = new ArrayList<>();
        for (int[] direction : directions) {
            Position current = from.offset(direction[0], direction[1]);
            while (current.isOnBoard()) {
                Piece target = board.getPieceAt(current);
                if (target == null) {
                    moves.add(new Move(from, current, null));
                } else {
                    if (isEnemy(target, piece)) {
                        moves.add(new Move(from, current, target));
                    }
                    break;
                }
                current = current.offset(direction[0], direction[1]);
            }
        }
        return moves;
    }

    protected List<Move> step(Position from, Board board, Piece piece, int[][] offsets) {
        List<Move> moves = new ArrayList<>();
        for (int[] offset : offsets) {
            Position destination = from.offset(offset[0], offset[1]);
            if (!destination.isOnBoard()) {
                continue;
            }
            Piece target = board.getPieceAt(destination);
            if (target == null || isEnemy(target, piece)) {
                moves.add(new Move(from, destination, target));
            }
        }
        return moves;
    }

    protected boolean isEnemy(Piece target, Piece piece) {
        return target != null && target.isWhite() != piece.isWhite();
    }
}
