package model;

import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class BoardTest {

    @Test
    void standardBoardHasPiecesOnStartingSquares() {
        BoardFixture board = BoardFixture.standard();
        assertEquals(PieceType.KING, board.pieceAt("e1").getType());
        assertTrue(board.pieceAt("e1").isWhite());
        assertEquals(PieceType.QUEEN, board.pieceAt("d8").getType());
        assertFalse(board.pieceAt("d8").isWhite());
        assertEquals(PieceType.PAWN, board.pieceAt("a2").getType());
        assertNull(board.pieceAt("e4"));
    }

    @Test
    void applyMoveMovesPieceAndMarksItMoved() {
        BoardFixture board = BoardFixture.standard().play("g1", "f3");
        assertNull(board.pieceAt("g1"));
        assertEquals(PieceType.KNIGHT, board.pieceAt("f3").getType());
        assertTrue(board.pieceAt("f3").hasMoved());
    }

    @Test
    void pinnedPieceCannotMove() {
        Board board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("e2", PieceType.ROOK, WHITE)
                .place("e8", PieceType.ROOK, BLACK)
                .build();
        assertEquals(squares("e3", "e4", "e5", "e6", "e7", "e8"), destinations(board.getLegalMoves(at("e2"))));
    }

    @Test
    void kingCannotMoveIntoCheck() {
        Board board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("d8", PieceType.ROOK, BLACK)
                .build();
        assertFalse(destinations(board.getLegalMoves(at("e1"))).contains(at("d1")));
        assertFalse(destinations(board.getLegalMoves(at("e1"))).contains(at("d2")));
    }

    @Test
    void kingCannotCaptureDefendedPiece() {
        Board board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("e2", PieceType.PAWN, BLACK)
                .place("d3", PieceType.PAWN, BLACK)
                .build();
        assertFalse(destinations(board.getLegalMoves(at("e1"))).contains(at("e2")));
    }

    @Test
    void movesMustResolveCheck() {
        Board board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("a2", PieceType.ROOK, WHITE)
                .place("e8", PieceType.ROOK, BLACK)
                .build();
        assertTrue(board.isInCheck(WHITE));
        assertEquals(squares("e2"), destinations(board.getLegalMoves(at("a2"))));
    }

    @Test
    void castlingMovesBothKingAndRook() {
        BoardFixture board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("h1", PieceType.ROOK, WHITE)
                .play("e1", "g1");
        assertEquals(PieceType.KING, board.pieceAt("g1").getType());
        assertEquals(PieceType.ROOK, board.pieceAt("f1").getType());
        assertNull(board.pieceAt("h1"));
    }

    @Test
    void enPassantRemovesCapturedPawn() {
        BoardFixture board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("e8", PieceType.KING, BLACK)
                .placeMoved("e5", PieceType.PAWN, WHITE)
                .place("d7", PieceType.PAWN, BLACK)
                .play("d7", "d5")
                .play("e5", "d6");
        assertEquals(PieceType.PAWN, board.pieceAt("d6").getType());
        assertNull(board.pieceAt("d5"));
    }

    @Test
    void promotionReplacesPawnWithChosenPiece() {
        Board board = BoardFixture.empty().placeMoved("a7", PieceType.PAWN, WHITE).build();
        board.applyMove(findMove(board, "a7", "a8"), PieceType.KNIGHT);
        assertEquals(PieceType.KNIGHT, board.getPieceAt(at("a8")).getType());
        assertTrue(board.getPieceAt(at("a8")).isWhite());
    }

    @Test
    void promotionDefaultsToQueen() {
        Board board = BoardFixture.empty().placeMoved("a7", PieceType.PAWN, WHITE).build();
        board.applyMove(findMove(board, "a7", "a8"), null);
        assertEquals(PieceType.QUEEN, board.getPieceAt(at("a8")).getType());
    }

    @Test
    void promotionToKingIsRejected() {
        Board board = BoardFixture.empty().placeMoved("a7", PieceType.PAWN, WHITE).build();
        Move move = findMove(board, "a7", "a8");
        assertThrows(IllegalArgumentException.class, () -> board.applyMove(move, PieceType.KING));
    }

    @Test
    void copyIsIndependentOfOriginal() {
        Board original = Board.standard();
        Board copy = original.copy();
        copy.applyMove(findMove(copy, "e2", "e4"), null);
        assertNotNull(original.getPieceAt(at("e2")));
        assertFalse(original.getPieceAt(at("e2")).hasMoved());
    }

    @Test
    void applyMoveFromEmptySquareFails() {
        Board board = Board.empty();
        Move move = new Move(at("e2"), at("e4"), null);
        assertThrows(IllegalArgumentException.class, () -> board.applyMove(move, null));
    }

    @Test
    void sideWithoutKingIsNeverInCheck() {
        Board board = BoardFixture.empty().place("e8", PieceType.ROOK, BLACK).build();
        assertFalse(board.isInCheck(WHITE));
    }
}
