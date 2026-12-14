package model.strategy;

import model.Board;
import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class SlidingAndKnightStrategyTest {

    private static int moveCount(PieceType type, String square) {
        Board board = BoardFixture.empty().place(square, type, WHITE).build();
        return board.getLegalMoves(at(square)).size();
    }

    @Test
    void openBoardMoveCountsFromCenter() {
        assertEquals(14, moveCount(PieceType.ROOK, "d4"));
        assertEquals(13, moveCount(PieceType.BISHOP, "d4"));
        assertEquals(27, moveCount(PieceType.QUEEN, "d4"));
        assertEquals(8, moveCount(PieceType.KNIGHT, "d4"));
    }

    @Test
    void knightInCornerHasTwoMoves() {
        assertEquals(2, moveCount(PieceType.KNIGHT, "a1"));
    }

    @Test
    void sliderStopsAtOwnPieceAndCapturesEnemy() {
        Board board = BoardFixture.empty()
                .place("a1", PieceType.ROOK, WHITE)
                .place("a3", PieceType.PAWN, WHITE)
                .place("c1", PieceType.PAWN, BLACK)
                .build();
        assertEquals(squares("a2", "b1", "c1"), destinations(board.getLegalMoves(at("a1"))));
    }

    @Test
    void knightJumpsOverPieces() {
        assertEquals(2, Board.standard().getLegalMoves(at("b1")).size());
    }
}
