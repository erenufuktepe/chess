package model.strategy;

import model.Board;
import model.Move;
import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class KingMoveStrategyTest {

    private static BoardFixture castlingSetup() {
        return BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("a1", PieceType.ROOK, WHITE)
                .place("h1", PieceType.ROOK, WHITE);
    }

    private static List<Move> castlingMoves(Board board) {
        return board.getLegalMoves(at("e1")).stream().filter(Move::isCastling).toList();
    }

    @Test
    void kingMovesOneSquareInEveryDirection() {
        Board board = BoardFixture.empty().placeMoved("d4", PieceType.KING, WHITE).build();
        assertEquals(8, board.getLegalMoves(at("d4")).size());
    }

    @Test
    void kingInCornerHasThreeMoves() {
        Board board = BoardFixture.empty().placeMoved("a1", PieceType.KING, WHITE).build();
        assertEquals(3, board.getLegalMoves(at("a1")).size());
    }

    @Test
    void canCastleBothSides() {
        assertEquals(squares("g1", "c1"), destinations(castlingMoves(castlingSetup().build())));
    }

    @Test
    void cannotCastleAfterKingMoved() {
        Board board = castlingSetup().play("e1", "e2").play("e2", "e1").build();
        assertTrue(castlingMoves(board).isEmpty());
    }

    @Test
    void cannotCastleWithMovedRook() {
        Board board = castlingSetup().play("h1", "h2").play("h2", "h1").build();
        assertEquals(squares("c1"), destinations(castlingMoves(board)));
    }

    @Test
    void cannotCastleWhileInCheck() {
        Board board = castlingSetup().place("e8", PieceType.ROOK, BLACK).build();
        assertTrue(castlingMoves(board).isEmpty());
    }

    @Test
    void cannotCastleThroughAttackedSquare() {
        Board board = castlingSetup().place("f8", PieceType.ROOK, BLACK).build();
        assertEquals(squares("c1"), destinations(castlingMoves(board)));
    }

    @Test
    void cannotCastleThroughPawnAttackedSquare() {
        Board board = castlingSetup().place("e2", PieceType.PAWN, BLACK).build();
        // e2 pawn attacks d1 and f1, blocking both sides
        assertTrue(castlingMoves(board).isEmpty());
    }

    @Test
    void cannotCastleWhenPathIsBlocked() {
        Board board = castlingSetup().place("b1", PieceType.KNIGHT, WHITE).build();
        assertEquals(squares("g1"), destinations(castlingMoves(board)));
    }

    @Test
    void queenSideCastlingAllowsAttackedRookPassageSquare() {
        // b1 is crossed only by the rook, so an attack there does not stop castling
        Board board = castlingSetup().place("b8", PieceType.ROOK, BLACK).build();
        assertTrue(destinations(castlingMoves(board)).contains(at("c1")));
    }
}
