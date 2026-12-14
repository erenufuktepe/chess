package model.strategy;

import model.Board;
import model.Move;
import model.enums.MoveType;
import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class PawnMoveStrategyTest {

    @Test
    void pawnOnStartRowCanMoveOneOrTwo() {
        Board board = Board.standard();
        assertEquals(squares("e3", "e4"), destinations(board.getLegalMoves(at("e2"))));
        assertEquals(MoveType.DOUBLE_PAWN_PUSH, findMove(board, "e2", "e4").getType());
    }

    @Test
    void blockedPawnCannotAdvance() {
        Board board = BoardFixture.empty()
                .place("e2", PieceType.PAWN, WHITE)
                .place("e3", PieceType.KNIGHT, BLACK)
                .build();
        assertTrue(board.getLegalMoves(at("e2")).isEmpty());
    }

    @Test
    void pawnCannotJumpOverBlockerOnDoubleStep() {
        Board board = BoardFixture.empty()
                .place("e2", PieceType.PAWN, WHITE)
                .place("e4", PieceType.KNIGHT, BLACK)
                .build();
        assertEquals(squares("e3"), destinations(board.getLegalMoves(at("e2"))));
    }

    @Test
    void pawnCapturesDiagonallyOnlyEnemies() {
        Board board = BoardFixture.empty()
                .placeMoved("e4", PieceType.PAWN, WHITE)
                .place("d5", PieceType.PAWN, BLACK)
                .place("f5", PieceType.PAWN, WHITE)
                .build();
        assertEquals(squares("e5", "d5"), destinations(board.getLegalMoves(at("e4"))));
    }

    @Test
    void reachingLastRowIsPromotion() {
        Board board = BoardFixture.empty()
                .placeMoved("b7", PieceType.PAWN, WHITE)
                .place("a8", PieceType.ROOK, BLACK)
                .build();
        List<Move> moves = board.getLegalMoves(at("b7"));
        assertEquals(2, moves.size());
        assertTrue(moves.stream().allMatch(Move::isPromotion));
    }

    @Test
    void enPassantAvailableRightAfterDoublePush() {
        Board board = BoardFixture.empty()
                .placeMoved("e5", PieceType.PAWN, WHITE)
                .place("d7", PieceType.PAWN, BLACK)
                .play("d7", "d5")
                .build();
        Move move = findMove(board, "e5", "d6");
        assertTrue(move.isEnPassant());
        assertEquals(PieceType.PAWN, move.getCapturedPiece().getType());
    }

    @Test
    void enPassantNotAvailableAfterSingleSteps() {
        Board board = BoardFixture.empty()
                .placeMoved("e5", PieceType.PAWN, WHITE)
                .place("d7", PieceType.PAWN, BLACK)
                .play("d7", "d6")
                .play("d6", "d5")
                .build();
        assertFalse(destinations(board.getLegalMoves(at("e5"))).contains(at("d6")));
    }

    @Test
    void enPassantExpiresAfterAnotherMove() {
        Board board = BoardFixture.empty()
                .placeMoved("e5", PieceType.PAWN, WHITE)
                .place("d7", PieceType.PAWN, BLACK)
                .place("h2", PieceType.PAWN, WHITE)
                .place("h7", PieceType.PAWN, BLACK)
                .play("d7", "d5")
                .play("h2", "h3")
                .play("h7", "h6")
                .build();
        assertFalse(destinations(board.getLegalMoves(at("e5"))).contains(at("d6")));
    }
}
