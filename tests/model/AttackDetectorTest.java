package model;

import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class AttackDetectorTest {

    @Test
    void pawnAttacksDiagonallyForwardOnly() {
        Board board = BoardFixture.empty().place("e4", PieceType.PAWN, WHITE).build();
        assertTrue(board.isSquareAttacked(at("d5"), WHITE));
        assertTrue(board.isSquareAttacked(at("f5"), WHITE));
        assertFalse(board.isSquareAttacked(at("e5"), WHITE));
        assertFalse(board.isSquareAttacked(at("d3"), WHITE));
    }

    @Test
    void blackPawnAttacksDownTheBoard() {
        Board board = BoardFixture.empty().place("e5", PieceType.PAWN, BLACK).build();
        assertTrue(board.isSquareAttacked(at("d4"), BLACK));
        assertFalse(board.isSquareAttacked(at("d6"), BLACK));
    }

    @Test
    void slidingAttackIsBlockedByAnyPiece() {
        Board board = BoardFixture.empty()
                .place("a1", PieceType.ROOK, BLACK)
                .place("a4", PieceType.PAWN, WHITE)
                .build();
        assertTrue(board.isSquareAttacked(at("a3"), BLACK));
        assertTrue(board.isSquareAttacked(at("a4"), BLACK));
        assertFalse(board.isSquareAttacked(at("a5"), BLACK));
    }

    @Test
    void queenAttacksStraightAndDiagonal() {
        Board board = BoardFixture.empty().place("d4", PieceType.QUEEN, WHITE).build();
        assertTrue(board.isSquareAttacked(at("d8"), WHITE));
        assertTrue(board.isSquareAttacked(at("h8"), WHITE));
        assertFalse(board.isSquareAttacked(at("e6"), WHITE));
    }

    @Test
    void rookDoesNotAttackDiagonally() {
        Board board = BoardFixture.empty().place("d4", PieceType.ROOK, WHITE).build();
        assertFalse(board.isSquareAttacked(at("e5"), WHITE));
    }

    @Test
    void knightAndKingAttackTheirSteps() {
        Board board = BoardFixture.empty()
                .place("b1", PieceType.KNIGHT, WHITE)
                .place("h8", PieceType.KING, BLACK)
                .build();
        assertTrue(board.isSquareAttacked(at("c3"), WHITE));
        assertTrue(board.isSquareAttacked(at("g7"), BLACK));
        assertFalse(board.isSquareAttacked(at("c3"), BLACK));
    }
}
