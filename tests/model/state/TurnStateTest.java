package model.state;

import model.enums.PieceType;
import model.factory.PieceFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TurnStateTest {

    @Test
    void whiteTurnSelectsOnlyWhitePieces() {
        GameState state = new WhiteTurnState();
        assertTrue(state.canSelect(PieceFactory.createPiece(PieceType.PAWN, true)));
        assertFalse(state.canSelect(PieceFactory.createPiece(PieceType.PAWN, false)));
        assertFalse(state.canSelect(null));
    }

    @Test
    void blackTurnSelectsOnlyBlackPieces() {
        GameState state = new BlackTurnState();
        assertTrue(state.canSelect(PieceFactory.createPiece(PieceType.PAWN, false)));
        assertFalse(state.canSelect(PieceFactory.createPiece(PieceType.PAWN, true)));
    }

    @Test
    void turnsAlternate() {
        GameState state = new WhiteTurnState();
        assertFalse(state.next().isWhiteTurn());
        assertTrue(state.next().next().isWhiteTurn());
    }
}
