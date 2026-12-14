package controller;

import model.Board;
import model.Move;
import model.enums.GameStatus;
import model.enums.PieceType;
import org.junit.jupiter.api.Test;
import support.BoardFixture;

import static org.junit.jupiter.api.Assertions.*;
import static support.BoardFixture.*;

class ChessControllerTest {

    private static void play(ChessController controller, String from, String to) {
        controller.makeMove(findMove(controller.getBoard(), from, to), PieceType.QUEEN);
    }

    @Test
    void newGameStartsWithWhiteInProgress() {
        ChessController controller = new ChessController();
        assertTrue(controller.getState().isWhiteTurn());
        assertEquals(GameStatus.IN_PROGRESS, controller.getStatus());
    }

    @Test
    void turnPassesAfterMove() {
        ChessController controller = new ChessController();
        play(controller, "e2", "e4");
        assertFalse(controller.getState().isWhiteTurn());
    }

    @Test
    void cannotSelectOpponentPieces() {
        ChessController controller = new ChessController();
        assertTrue(controller.getLegalMoves(at("e7")).isEmpty());
    }

    @Test
    void illegalMoveIsRejected() {
        ChessController controller = new ChessController();
        Move bogus = new Move(at("e2"), at("e5"), null);
        assertThrows(IllegalArgumentException.class, () -> controller.makeMove(bogus, null));
        assertTrue(controller.getState().isWhiteTurn());
    }

    @Test
    void opponentMoveIsRejected() {
        ChessController controller = new ChessController();
        Move blackMove = findMove(controller.getBoard(), "e7", "e5");
        assertThrows(IllegalArgumentException.class, () -> controller.makeMove(blackMove, null));
    }

    @Test
    void foolsMateIsCheckmateAndEndsGame() {
        ChessController controller = new ChessController();
        play(controller, "f2", "f3");
        play(controller, "e7", "e5");
        play(controller, "g2", "g4");
        play(controller, "d8", "h4");
        assertEquals(GameStatus.CHECKMATE, controller.getStatus());
        assertTrue(controller.getLegalMoves(at("a2")).isEmpty());
    }

    @Test
    void checkIsReported() {
        Board board = BoardFixture.empty()
                .place("e1", PieceType.KING, WHITE)
                .place("e8", PieceType.KING, BLACK)
                .place("a2", PieceType.ROOK, WHITE)
                .build();
        ChessController controller = new ChessController(board);
        play(controller, "a2", "a8");
        assertEquals(GameStatus.CHECK, controller.getStatus());
    }

    @Test
    void stalemateIsDetected() {
        Board board = BoardFixture.empty()
                .placeMoved("a8", PieceType.KING, BLACK)
                .placeMoved("c7", PieceType.KING, WHITE)
                .place("b5", PieceType.QUEEN, WHITE)
                .build();
        ChessController controller = new ChessController(board);
        play(controller, "b5", "b6");
        assertEquals(GameStatus.STALEMATE, controller.getStatus());
    }
}
