package model.strategy;

import model.Board;
import model.Directions;
import model.Move;
import model.pieces.Piece;
import model.Position;

import java.util.List;

public class BishopMoveStrategy extends BaseMoveStrategy {
    @Override
    public List<Move> getCandidateMoves(Position currentPosition, Board board, Piece piece) {
        return slide(currentPosition, board, piece, Directions.DIAGONAL);
    }
}
