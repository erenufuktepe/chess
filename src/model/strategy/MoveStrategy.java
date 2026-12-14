package model.strategy;

import model.Board;
import model.Move;
import model.pieces.Piece;
import model.Position;

import java.util.List;

public interface MoveStrategy {
    List<Move> getCandidateMoves(Position currentPosition, Board board, Piece piece);
}
